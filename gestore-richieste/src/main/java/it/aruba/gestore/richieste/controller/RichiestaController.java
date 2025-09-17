package it.aruba.gestore.richieste.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import it.aruba.gestore.richieste.dto.RichiestaRequest;
import it.aruba.gestore.richieste.dto.RichiestaResponse;
import it.aruba.gestore.richieste.service.RichiestaService;

@RestController
@RequestMapping("/v1/richieste")
public class RichiestaController {

	@Autowired
	private RichiestaService service;

	@PostMapping("/inserisciRichiesta")
	public ResponseEntity<RichiestaResponse> inserisciRichiesta(@RequestBody RichiestaRequest dto) {
		return service.inserisciRichiesta(dto);
	}

	@PatchMapping("/{idRichiesta}/stato")
	public ResponseEntity<RichiestaResponse> aggiornaStato(@PathVariable("idRichiesta") String idRichiesta,
			@RequestParam("stato") String stato) {
		return service.aggiornaStato(idRichiesta, stato);
	}

	@GetMapping("/{idRichiesta}")
	public ResponseEntity<RichiestaResponse> richiestaById(@PathVariable("idRichiesta") String idRichiesta) {
		return service.richiestaById(idRichiesta);
	}
}
