package it.aruba.gestore.richieste.utils;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.reactive.function.client.ExchangeFilterFunction;

import it.aruba.gestore.richieste.dto.RichiestaResponse;
import it.aruba.gestore.richieste.entity.Richiesta;
import it.aruba.gestore.richieste.entity.Richiesta.Destinataro;
import it.aruba.gestore.richieste.enums.StatoRichiesta;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;
@Slf4j
public class RichiesteUtils {
	public static RichiestaResponse extracted(Richiesta richiestaInserita) {
		RichiestaResponse richiestaResponse = RichiestaResponse.builder().id(richiestaInserita.getId())
				.tipologiaInvio(richiestaInserita.getTipologiaInvio()).stato(mapStato(richiestaInserita.getStato()))
				.dataCreazione(richiestaInserita.getDataCreazione())
				.dataAggiornamento(richiestaInserita.getDataAggiornamento())
				.destinatari(mapDestinatari(richiestaInserita.getDestinatari()))
				.documenti(mapDocumenti(richiestaInserita.getDocumenti())).build();
		return richiestaResponse;
	}
	public static List<RichiestaResponse.DestinatarioDTO> mapDestinatari(List<Destinataro> destinatari) {
		if (destinatari == null)
			return Collections.emptyList();
		return destinatari.stream().map(d -> RichiestaResponse.DestinatarioDTO.builder().id(d.getId())
				.email(d.getEmail()).attivo(d.isAttivo()).build()).collect(Collectors.toList());
	}
	
	public static RichiestaResponse.StatoDTO mapStato(int stato){
		return RichiestaResponse.StatoDTO.builder().codice(stato).desc(StatoRichiesta.getDescrizioneByCodice(stato)).isStatoFinale(StatoRichiesta.isStatoFinaleByCodice(stato)).build();
	}

	public static List<RichiestaResponse.DocumentoDTO> mapDocumenti(List<Richiesta.Documento> documenti) {
		if (documenti == null)
			return Collections.emptyList();
		return documenti.stream().map(doc -> RichiestaResponse.DocumentoDTO.builder().nomeFile(doc.getNomeFile())
				.tipo(doc.getTipo()).path(doc.getPath()).build()).collect(Collectors.toList());
	}
	
	public static ExchangeFilterFunction logRequest() {
	    return ExchangeFilterFunction.ofRequestProcessor(clientRequest -> {
	        log.info("Request: {} {}", clientRequest.method(), clientRequest.url());
	        clientRequest.headers().forEach((name, values) -> values.forEach(value -> log.info("{}={}", name, value)));
	        return Mono.just(clientRequest);
	    });
	}

	public static ExchangeFilterFunction logResponse() {
	    return ExchangeFilterFunction.ofResponseProcessor(clientResponse -> {
	        log.info("Response status: {}", clientResponse.statusCode());
	        clientResponse.headers().asHttpHeaders()
	                .forEach((name, values) -> values.forEach(value -> log.info("{}={}", name, value)));
	        return Mono.just(clientResponse);
	    });
	}

}
