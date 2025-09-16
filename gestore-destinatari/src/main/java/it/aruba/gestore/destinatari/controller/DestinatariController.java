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

@RestController
@RequestMapping("/v1/destinatari")
public class DestinatariController {
	
	@Autowired
	private DestinatarioService service;

    @PostMapping("crea")
    public ResponseEntity<DestinatarioResponse> crea(@RequestBody DestinatarioRequest destinatario) {
        return service.crea(destinatario);
    }
    
    @PatchMapping("/stato/{email}/{stato}")
    public ResponseEntity<DestinatarioResponse> aggiornaStato(
            @PathVariable String email, 
            @PathVariable StatoDestinatario stato) {
        return service.aggiornaStato(email, stato);
    }
    
    @GetMapping("/{email}")
    public ResponseEntity<DestinatarioResponse> recupera(@PathVariable String email) {
        return service.recuperaPerEmail(email);
    }
}
