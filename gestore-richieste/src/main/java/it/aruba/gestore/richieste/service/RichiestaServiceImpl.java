package it.aruba.gestore.richieste.service;

import java.time.Instant;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import it.aruba.core.EventoRichiesta;
import it.aruba.gestore.richieste.dto.RichiestaRequest;
import it.aruba.gestore.richieste.dto.RichiestaResponse;
import it.aruba.gestore.richieste.entity.Richiesta;
import it.aruba.gestore.richieste.entity.Richiesta.Destinataro;
import it.aruba.gestore.richieste.enums.StatoRichiesta;
import it.aruba.gestore.richieste.exception.RichiestaNonTrovataException;
import it.aruba.gestore.richieste.repository.RequestRepository;
import it.aruba.gestore.richieste.utils.RichiesteUtils;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Service
@Slf4j
public class RichiestaServiceImpl implements RichiestaService {
	
	
	@Autowired
	private RequestRepository repository;
	@Autowired
	private KafkaTemplate<String, EventoRichiesta> kafkaTemplate;
	@Autowired
	private WebClient.Builder webClientBuilder;
	@Value("${endpoint.gestore.destinatari}")
	private String endpoint;
	


	@Override
	public ResponseEntity<RichiestaResponse> inserisciRichiesta(RichiestaRequest dto) {
		Richiesta richiesta = Richiesta.builder().id(UUID.randomUUID().toString())
				.tipologiaInvio(dto.getTipologiaInvio()).stato(StatoRichiesta.IN_ATTESA.getCodice())
				.destinatari(dto.getDestinatari().stream().map(email -> recuperaDestinatario(email)).toList())
				.documenti(dto.getDocumenti().stream().map(nomeFile -> new Richiesta.Documento(nomeFile, "pdf", "path"))
						.toList())
				.dataAggiornamento(Instant.now()).dataCreazione(Instant.now()).build();

		Richiesta richiestaInserita = repository.save(richiesta);
		publishRichiestaEvento(StatoRichiesta.getDescrizioneByCodice(richiestaInserita.getStato()), richiestaInserita.getId().toString());
		RichiestaResponse richiestaResponse = RichiesteUtils.extracted(richiestaInserita);

		return new ResponseEntity<RichiestaResponse>(richiestaResponse, HttpStatus.OK);
	}

	

	private Richiesta.Destinataro recuperaDestinatario(String email) {
	    WebClient webClient = webClientBuilder
	            .baseUrl(endpoint)
	            .filter(RichiesteUtils.logRequest())   
	            .filter(RichiesteUtils.logResponse()) 
	            .build();
	    

		Destinataro destinatario = webClient.get().uri("v1/destinatari/{email}", email).retrieve()
				.bodyToMono(Richiesta.Destinataro.class)
				.onErrorResume(e -> Mono.just(new Richiesta.Destinataro("", email, false))).block();
		
		return destinatario;

	}

	@Override
	public ResponseEntity<RichiestaResponse> aggiornaStato(String idRichiesta, int nuovoStato) {
		Richiesta richiesta = repository.findById(idRichiesta).orElseThrow(
				() -> new RichiestaNonTrovataException(String.format("Richiesta non trovata - id=[%s]", idRichiesta)));

		  if (nuovoStato != richiesta.getStato() ) {
		        richiesta.setStato(nuovoStato);
		        richiesta.setDataAggiornamento(Instant.now());
		        richiesta = repository.save(richiesta);
		        publishRichiestaEvento(StatoRichiesta.getDescrizioneByCodice(nuovoStato), richiesta.getId());
		    }
		RichiestaResponse richiestaResponse = RichiesteUtils.extracted(richiesta);

		return new ResponseEntity<RichiestaResponse>(richiestaResponse, HttpStatus.OK);
	}

	@Override
	public ResponseEntity<RichiestaResponse> richiestaById(String idRichiesta) {
		Richiesta richiesta = repository.findById(idRichiesta).orElseThrow(
				() -> new RichiestaNonTrovataException(String.format("Richiesta non trovata - ID=[%s]", idRichiesta)));

		RichiestaResponse richiestaResponse = RichiesteUtils.extracted(richiesta);
		return new ResponseEntity<RichiestaResponse>(richiestaResponse, HttpStatus.OK);

	}

	private void publishRichiestaEvento(String stato, String idRichiesta) {
		EventoRichiesta evento = new EventoRichiesta(idRichiesta, stato, Instant.now());
		kafkaTemplate.send("evento-richiesta-topic", idRichiesta, evento);
	}
	
	
}
