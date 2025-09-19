package it.aruba.gestore.richieste.service;

import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.WebClient;

import it.aruba.gestore.richieste.dto.RichiestaRequest;
import it.aruba.gestore.richieste.dto.RichiestaResponse;
import it.aruba.gestore.richieste.entity.Richiesta;
import it.aruba.gestore.richieste.entity.Richiesta.Destinataro;
import it.aruba.core.EventoRichiesta;
import it.aruba.gestore.richieste.exception.RichiestaNonTrovataException;
import it.aruba.gestore.richieste.repository.RequestRepository;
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
	
	private static final String STATO_INIZIALE = "INSERITA";


	@Override
	public ResponseEntity<RichiestaResponse> inserisciRichiesta(RichiestaRequest dto) {
		Richiesta richiesta = Richiesta.builder().id(UUID.randomUUID().toString())
				.tipologiaInvio(dto.getTipologiaInvio()).stato(STATO_INIZIALE)
				.destinatari(dto.getDestinatari().stream().map(email -> recuperaDestinatario(email)).toList())
				.documenti(dto.getDocumenti().stream().map(nomeFile -> new Richiesta.Documento(nomeFile, "pdf", "path"))
						.toList())
				.dataAggiornamento(Instant.now()).dataCreazione(Instant.now()).build();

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
	    WebClient webClient = webClientBuilder
	            .baseUrl(endpoint)
	            .filter(logRequest())   
	            .filter(logResponse()) 
	            .build();
	    

		Destinataro destinatario = webClient.get().uri("v1/destinatari/{email}", email).retrieve()
				.bodyToMono(Richiesta.Destinataro.class)
				.onErrorResume(e -> Mono.just(new Richiesta.Destinataro("", email, false))).block();
		
		return destinatario;

	}

	@Override
	public ResponseEntity<RichiestaResponse> aggiornaStato(String idRichiesta, String nuovoStato) {
		Richiesta richiesta = repository.findById(idRichiesta).orElseThrow(
				() -> new RichiestaNonTrovataException(String.format("Richiesta non trovata - id=[%s]", idRichiesta)));

		  if (!richiesta.getStato().equals(nuovoStato)) {
		        richiesta.setStato(nuovoStato);
		        richiesta.setDataAggiornamento(Instant.now());
		        richiesta = repository.save(richiesta);
		        publishRichiestaEvento(nuovoStato, richiesta.getId());
		    }
		RichiestaResponse richiestaResponse = extracted(richiesta);

		return new ResponseEntity<RichiestaResponse>(richiestaResponse, HttpStatus.OK);
	}

	@Override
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
	
	private ExchangeFilterFunction logRequest() {
	    return ExchangeFilterFunction.ofRequestProcessor(clientRequest -> {
	        log.info("Request: {} {}", clientRequest.method(), clientRequest.url());
	        clientRequest.headers().forEach((name, values) -> values.forEach(value -> log.info("{}={}", name, value)));
	        return Mono.just(clientRequest);
	    });
	}

	private ExchangeFilterFunction logResponse() {
	    return ExchangeFilterFunction.ofResponseProcessor(clientResponse -> {
	        log.info("Response status: {}", clientResponse.statusCode());
	        clientResponse.headers().asHttpHeaders()
	                .forEach((name, values) -> values.forEach(value -> log.info("{}={}", name, value)));
	        return Mono.just(clientResponse);
	    });
	}

}
