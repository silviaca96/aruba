package it.aruba.gestore.destinatari.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import it.aruba.gestore.destinatari.exception.DestinatarioGenericException;
import it.aruba.gestore.destinatari.exception.DestinatarioNonValidoException;
import it.aruba.gestore.destinatari.exception.DestinatarioNotFoundException;

@RestControllerAdvice
public class RestControllerExceptionHandler {
	
    @ExceptionHandler(DestinatarioNonValidoException.class)
    public ResponseEntity<String> handleException(DestinatarioNonValidoException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }

    @ExceptionHandler(DestinatarioGenericException.class)
    public ResponseEntity<String> handleException(DestinatarioGenericException ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
    }
    
    @ExceptionHandler(DestinatarioNotFoundException.class)
    public ResponseEntity<String> handleException(DestinatarioNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}
