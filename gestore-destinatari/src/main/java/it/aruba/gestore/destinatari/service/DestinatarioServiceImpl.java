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
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class DestinatarioServiceImpl implements DestinatarioService {

    @Autowired
    private DestinatarioRepository repository;

    @Transactional
    @Override
    public ResponseEntity<DestinatarioResponse> crea(DestinatarioRequest dto) {
        log.debug("Creazione destinatario - email={}", dto.getEmail());
        DestinarioValidator.validate(dto);

        Destinatario esistente = repository.findByEmail(dto.getEmail());
        if (esistente != null) {
            log.error("Destinatario già esistente - email={}", dto.getEmail());
            throw new DestinatarioNonValidoException(String.format("Destinario già esistente - email=[%s]", dto.getEmail()));
        }

        Destinatario destinatario = new Destinatario();
        destinatario.setEmail(dto.getEmail());
        destinatario.setStato(StatoDestinatario.ATTIVO.getCodice());

        Destinatario salvato = repository.save(destinatario);
        log.debug("Destinatario salvato con id={}", salvato.getId());

        DestinatarioResponse destinatarioInserito = DestinatarioResponse.builder()
                .id(salvato.getId().toString())
                .email(salvato.getEmail())
                .attivo(destinatario.getStato() == StatoDestinatario.ATTIVO.getCodice())
                .build();

        return new ResponseEntity<>(destinatarioInserito, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<DestinatarioResponse> recuperaPerEmail(String email) {
        log.debug("Recupero destinatario per email={}", email);
        Destinatario destinatario = repository.findByEmail(email);

        if (destinatario == null) {
            throw new DestinatarioNotFoundException(String.format("Destinario non trovato - email=[%s]", email));
        }

        DestinatarioResponse response = DestinatarioResponse.builder()
                .id(destinatario.getId().toString())
                .email(destinatario.getEmail())
                .attivo(destinatario.getStato() == StatoDestinatario.ATTIVO.getCodice())
                .build();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<DestinatarioResponse> aggiornaStato(String email, StatoDestinatario statoRequest) {
        log.debug("Aggiornamento stato destinatario - email={}, nuovo stato={}", email, statoRequest);
        Destinatario destinatario = repository.findByEmail(email);

        if (destinatario == null) {
            throw new DestinatarioNotFoundException(String.format("Destinario non trovato - email=[%s]", email));
        }

        if (destinatario.getStato() != statoRequest.getCodice()) {
            destinatario.setStato(statoRequest.getCodice());
            destinatario = repository.save(destinatario);
            log.debug("Destinatario aggiornato - id={}, nuovo stato={}", destinatario.getId(), statoRequest);
        } else {
            log.debug("Stato destinatario invariato - id={}, stato={}", destinatario.getId(), statoRequest);
        }

        DestinatarioResponse destinatarioAggiornato = DestinatarioResponse.builder()
                .id(destinatario.getId().toString())
                .email(destinatario.getEmail())
                .attivo(destinatario.getStato() == StatoDestinatario.ATTIVO.getCodice())
                .build();

        return new ResponseEntity<>(destinatarioAggiornato, HttpStatus.OK);
    }
}
