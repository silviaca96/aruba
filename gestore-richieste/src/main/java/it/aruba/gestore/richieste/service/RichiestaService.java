package it.aruba.gestore.richieste.service;

import org.springframework.http.ResponseEntity;

import it.aruba.gestore.richieste.dto.RichiestaRequest;
import it.aruba.gestore.richieste.dto.RichiestaResponse;

public interface RichiestaService {
	
	public ResponseEntity<RichiestaResponse> inserisciRichiesta(RichiestaRequest dto);
	public ResponseEntity<RichiestaResponse> aggiornaStato(String idRichiesta, String nuovoStato);
	public ResponseEntity<RichiestaResponse> richiestaById(String idRichiesta);

}
