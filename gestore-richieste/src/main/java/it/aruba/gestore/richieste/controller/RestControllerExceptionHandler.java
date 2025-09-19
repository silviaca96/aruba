package it.aruba.gestore.richieste.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import it.aruba.core.ErrorResponse;
import it.aruba.gestore.richieste.exception.RichiestaNonTrovataException;

@RestControllerAdvice
public class RestControllerExceptionHandler {
	
    @ExceptionHandler(RichiestaNonTrovataException.class)
    public ResponseEntity<ErrorResponse> handleException(RichiestaNonTrovataException ex) {
    	return new ResponseEntity<>(new ErrorResponse(HttpStatus.NOT_FOUND.value(),
				HttpStatus.NOT_FOUND.getReasonPhrase(), ex.getMessage()), HttpStatus.NOT_FOUND);    }

 
}