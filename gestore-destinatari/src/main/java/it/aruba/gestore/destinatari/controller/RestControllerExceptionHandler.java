package it.aruba.gestore.destinatari.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import it.aruba.core.ErrorResponse;
import it.aruba.gestore.destinatari.exception.DestinatarioGenericException;
import it.aruba.gestore.destinatari.exception.DestinatarioNonValidoException;
import it.aruba.gestore.destinatari.exception.DestinatarioNotFoundException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class RestControllerExceptionHandler {

    @ExceptionHandler(DestinatarioNonValidoException.class)
    public ResponseEntity<ErrorResponse> handleException(DestinatarioNonValidoException ex) {
        log.error("DestinatarioNonValidoException: {}", ex.getMessage(), ex);
        ErrorResponse error = new ErrorResponse(HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.getReasonPhrase(), ex.getMessage());
        log.error("Response Error: {}", error);
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DestinatarioGenericException.class)
    public ResponseEntity<ErrorResponse> handleException(DestinatarioGenericException ex) {
        log.error("DestinatarioGenericException: {}", ex.getMessage(), ex);
        ErrorResponse error = new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(), ex.getMessage());
        log.error("Response Error: {}", error);
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(DestinatarioNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleException(DestinatarioNotFoundException ex) {
        log.error("DestinatarioNotFoundException: {}", ex.getMessage(), ex);
        ErrorResponse error = new ErrorResponse(HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(), ex.getMessage());
        log.error("Response Error: {}", error);
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
}
