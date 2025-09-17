package it.aruba.gestore.richieste.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import it.aruba.gestore.richieste.exception.RichiestaNonTrovataException;

@RestControllerAdvice
public class RestControllerExceptionHandler {
	
    @ExceptionHandler(RichiestaNonTrovataException.class)
    public ResponseEntity<String> handleException(RichiestaNonTrovataException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

 
}