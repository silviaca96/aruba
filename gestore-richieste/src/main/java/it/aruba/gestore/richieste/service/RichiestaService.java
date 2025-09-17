package it.aruba.gestore.richieste.service;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import it.aruba.gestore.richieste.dto.RichiestaRequest;
import it.aruba.gestore.richieste.dto.RichiestaResponse;
import it.aruba.gestore.richieste.entity.Richiesta;
import it.aruba.gestore.richieste.entity.Richiesta.Destinataro;
import it.aruba.core.EventoRichiesta;
import it.aruba.gestore.richieste.exception.RichiestaNonTrovataException;
import it.aruba.gestore.richieste.repository.RequestRepository;
import reactor.core.publisher.Mono;

@Service
public class RichiestaService {
	@Autowired
	private RequestRepository repository;
	@Autowired
	private KafkaTemplate<String, EventoRichiesta> kafkaTemplate;
	@Autowired
	private WebClient.Builder webClientBuilder;
	@Value("${endpoint.gestore.destinatari}")
	private String endpoint;

	public ResponseEntity<RichiestaResponse> inserisciRichiesta(RichiestaRequest dto) {
		Richiesta richiesta = Richiesta.builder().id(UUID.randomUUID().toString())
				.tipologiaInvio(dto.getTipologiaInvio()).stato("INSERITA")
				.destinatari(dto.getDestinatari().stream().map(email -> recuperaDestinatario(email)).toList())
				.documenti(dto.getDocumenti().stream().map(nomeFile -> new Richiesta.Documento(nomeFile, "pdf", "path"))
						.toList())
				.dataAggiornamento(LocalDate.now()).dataCreazione(LocalDate.now()).build();

		Richiesta richiestaInserita = repository.save(richiesta);
		publishRichiestaEvento(richiestaInserita.getStato(), richiestaInserita.getId().toString());
		RichiestaResponse richiestaResponse = extracted(richiestaInserita);

		return new ResponseEntity<RichiestaResponse>(richiestaResponse, HttpStatus.OK);
	}

	private RichiestaResponse extracted(Richiesta richiestaInserita) {
		RichiestaResponse richiestaResponse = RichiestaResponse.builder().id(richiestaInserita.getId())
				.tipologiaInvio(richiestaInserita.getTipologiaInvio()).stato(richiestaInserita.getStato())
				.dataCreazione(richiestaInserita.getDataCreazione())
				.dataAggiornamento(richiestaInserita.getDataAggiornamento())
				.destinatari(mapDestinatari(richiestaInserita.getDestinatari()))
				.documenti(mapDocumenti(richiestaInserita.getDocumenti())).build();
		return richiestaResponse;
	}

	private List<RichiestaResponse.DestinatarioDTO> mapDestinatari(List<Destinataro> destinatari) {
		if (destinatari == null)
			return Collections.emptyList();
		return destinatari.stream().map(d -> RichiestaResponse.DestinatarioDTO.builder().id(d.getId())
				.email(d.getEmail()).attivo(d.isAttivo()).build()).collect(Collectors.toList());
	}

	private List<RichiestaResponse.DocumentoDTO> mapDocumenti(List<Richiesta.Documento> documenti) {
		if (documenti == null)
			return Collections.emptyList();
		return documenti.stream().map(doc -> RichiestaResponse.DocumentoDTO.builder().nomeFile(doc.getNomeFile())
				.tipo(doc.getTipo()).path(doc.getPath()).build()).collect(Collectors.toList());
	}

	private Richiesta.Destinataro recuperaDestinatario(String email) {
		WebClient webClient = webClientBuilder.baseUrl(endpoint).build();

		Destinataro destinatario = webClient.get().uri("/destinatario/{email}", email).retrieve()
				.bodyToMono(Richiesta.Destinataro.class)
				.onErrorResume(e -> Mono.just(new Richiesta.Destinataro("", email, false))).block();
		
		return destinatario;

	}

	public ResponseEntity<RichiestaResponse> aggiornaStato(String idRichiesta, String nuovoStato) {
		Richiesta richiesta = repository.findById(idRichiesta).orElseThrow(
				() -> new RichiestaNonTrovataException(String.format("Richiesta non trovata - id=[%s]", idRichiesta)));

		  if (!richiesta.getStato().equals(nuovoStato)) {
		        richiesta.setStato(nuovoStato);
		        richiesta.setDataAggiornamento(LocalDate.now());
		        richiesta = repository.save(richiesta);
		        publishRichiestaEvento(nuovoStato, richiesta.getId());
		    }
		RichiestaResponse richiestaResponse = extracted(richiesta);

		return new ResponseEntity<RichiestaResponse>(richiestaResponse, HttpStatus.OK);
	}

	public ResponseEntity<RichiestaResponse> richiestaById(String idRichiesta) {
		Richiesta richiesta = repository.findById(idRichiesta).orElseThrow(
				() -> new RichiestaNonTrovataException(String.format("Richiesta non trovata - ID=[%s]", idRichiesta)));

		RichiestaResponse richiestaResponse = extracted(richiesta);
		return new ResponseEntity<RichiestaResponse>(richiestaResponse, HttpStatus.OK);

	}

	private void publishRichiestaEvento(String stato, String idRichiesta) {
		EventoRichiesta evento = new EventoRichiesta(idRichiesta, stato, Instant.now());
		kafkaTemplate.send("evento-richiesta-topic", idRichiesta, evento);
	}

}
