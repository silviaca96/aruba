package it.aruba.gestore.destinatari.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import it.aruba.core.ErrorResponse;
import it.aruba.gestore.destinatari.exception.DestinatarioGenericException;
import it.aruba.gestore.destinatari.exception.DestinatarioNonValidoException;
import it.aruba.gestore.destinatari.exception.DestinatarioNotFoundException;

@RestControllerAdvice
public class RestControllerExceptionHandler {
	
	@ExceptionHandler
	public ResponseEntity<ErrorResponse> handleException(DestinatarioNonValidoException ex) {
		return new ResponseEntity<>(new ErrorResponse(HttpStatus.BAD_REQUEST.value(),
				HttpStatus.BAD_REQUEST.getReasonPhrase(), ex.getMessage()), HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(DestinatarioGenericException.class)
	public ResponseEntity<ErrorResponse> handleException(DestinatarioGenericException ex) {
		return new ResponseEntity<>(new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(),
				HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(), ex.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
	}

	@ExceptionHandler(DestinatarioNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleException(DestinatarioNotFoundException ex) {
		return new ResponseEntity<>(new ErrorResponse(HttpStatus.NOT_FOUND.value(),
				HttpStatus.NOT_FOUND.getReasonPhrase(), ex.getMessage()), HttpStatus.NOT_FOUND);
	}
}
