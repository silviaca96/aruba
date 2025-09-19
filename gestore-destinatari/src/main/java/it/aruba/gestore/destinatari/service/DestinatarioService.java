package it.aruba.gestore.destinatari.service;

import org.springframework.http.ResponseEntity;

import it.aruba.gestore.destinatari.dto.DestinatarioRequest;
import it.aruba.gestore.destinatari.dto.DestinatarioResponse;
import it.aruba.gestore.destinatari.enums.StatoDestinatario;

public interface DestinatarioService {
	public ResponseEntity<DestinatarioResponse> crea(DestinatarioRequest dto);
	public ResponseEntity<DestinatarioResponse> recuperaPerEmail(String email);
	public ResponseEntity<DestinatarioResponse> aggiornaStato(String email, StatoDestinatario statoDest);

}
