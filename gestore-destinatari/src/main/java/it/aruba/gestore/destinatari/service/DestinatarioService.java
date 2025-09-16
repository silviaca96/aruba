package it.aruba.gestore.destinatari.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import it.aruba.gestore.destinatari.dto.DestinatarioRequest;
import it.aruba.gestore.destinatari.dto.DestinatarioResponse;
import it.aruba.gestore.destinatari.entity.Destinatario;
import it.aruba.gestore.destinatari.enums.StatoDestinatario;
import it.aruba.gestore.destinatari.exception.DestinatarioNonValidoException;
import it.aruba.gestore.destinatari.exception.DestinatarioNotFoundException;
import it.aruba.gestore.destinatari.repository.DestinatarioRepository;
import it.aruba.gestore.destinatari.validation.DestinarioValidator;

@Service
public class DestinatarioService {

	@Autowired
	private DestinatarioRepository repository;

	public ResponseEntity<DestinatarioResponse> crea(DestinatarioRequest dto) {
		DestinarioValidator.validate(dto);

		Destinatario esistente = repository.findByEmail(dto.getEmail());
		if (esistente != null) {
			throw new DestinatarioNonValidoException(String.format("Destinario già esistente - email=[%s]",dto.getEmail() ));
		}

		Destinatario destinatario = new Destinatario();
		destinatario.setEmail(dto.getEmail());
		destinatario.setStato(StatoDestinatario.ATTIVO.getCodice());

		Destinatario salvato = repository.save(destinatario);

		DestinatarioResponse destinatarioInserito = DestinatarioResponse.builder().id(salvato.getId().toString())
				.email(salvato.getEmail())
				.attivo(destinatario.getStato() == StatoDestinatario.ATTIVO.getCodice()).build();

		return new ResponseEntity<DestinatarioResponse>(destinatarioInserito, HttpStatus.OK);
	}

	
	public ResponseEntity<DestinatarioResponse> recuperaPerEmail(String email) {
	    Destinatario destinatario = repository.findByEmail(email);
	    
	    if (destinatario == null) {
			throw new DestinatarioNotFoundException(String.format("Destinario non trovato - email=[%s]",email ));
	    }

	    DestinatarioResponse response = DestinatarioResponse.builder()
	            .id(destinatario.getId().toString())
	            .email(destinatario.getEmail())
	            .attivo(destinatario.getStato() == StatoDestinatario.ATTIVO.getCodice())
	            .build();

	    return new ResponseEntity<>(response, HttpStatus.OK);
	}

	public ResponseEntity<DestinatarioResponse> aggiornaStato(String email, StatoDestinatario statoRequest) {
		Destinatario destinatario = repository.findByEmail(email);
		if (destinatario == null) {
			throw new DestinatarioNotFoundException(String.format("Destinario non trovato - email=[%s]",email ));
		}

		  if (destinatario.getStato() != statoRequest.getCodice()) {
		        destinatario.setStato(statoRequest.getCodice());
		        destinatario = repository.save(destinatario);
		    }
		DestinatarioResponse destinatarioAggiornato = DestinatarioResponse.builder().id(destinatario.getId().toString())
				.email(destinatario.getEmail())
				.attivo(destinatario.getStato() == StatoDestinatario.ATTIVO.getCodice()).build();

		return new ResponseEntity<DestinatarioResponse>(destinatarioAggiornato, HttpStatus.OK);
	}
}
