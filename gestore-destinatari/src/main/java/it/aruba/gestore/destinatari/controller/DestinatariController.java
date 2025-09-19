package it.aruba.gestore.destinatari.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.aruba.gestore.destinatari.dto.DestinatarioRequest;
import it.aruba.gestore.destinatari.dto.DestinatarioResponse;
import it.aruba.gestore.destinatari.enums.StatoDestinatario;
import it.aruba.gestore.destinatari.service.DestinatarioService;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/v1/destinatari")
public class DestinatariController {

	@Autowired
	private DestinatarioService service;

	@PostMapping("crea")
	public ResponseEntity<DestinatarioResponse> crea(@RequestBody DestinatarioRequest destinatario) {
		log.debug("POST /v1/destinatari/crea - request: {}", destinatario);
		ResponseEntity<DestinatarioResponse> response = service.crea(destinatario);
		log.info("Response: status={}, body={}", response.getStatusCode(), response.getBody());
		return response;
	}

	@PatchMapping("/stato/{email}/{stato}")
	public ResponseEntity<DestinatarioResponse> aggiornaStato(@PathVariable String email,
			@PathVariable StatoDestinatario stato) {
		log.debug("PATCH /v1/destinatari/stato/{}/{} ", email, stato);
		ResponseEntity<DestinatarioResponse> response = service.aggiornaStato(email, stato);
		log.info("Response: httpStatus={}, response={}", response.getStatusCode(), response.getBody());
		return response;
	}

	@GetMapping("/{email:.+}")
	public ResponseEntity<DestinatarioResponse> recupera(@PathVariable String email) {
		log.info("GET /v1/destinatari/{}", email);
		ResponseEntity<DestinatarioResponse> response = service.recuperaPerEmail(email);
		log.info("Response: status={}, response={}", response.getStatusCode(), response.getBody());
		return response;
	}

}
