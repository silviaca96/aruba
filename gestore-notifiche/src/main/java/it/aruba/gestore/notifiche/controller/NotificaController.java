package it.aruba.gestore.notifiche.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import it.aruba.gestore.notifiche.entity.Notifica;
import it.aruba.gestore.notifiche.service.NotificheService;

import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/v1/notifiche")
public class NotificaController {

	@Autowired
	private NotificheService service;

	@GetMapping(value = "/{idRichiesta}", produces = { MediaType.TEXT_EVENT_STREAM_VALUE })
	public Flux<Notifica> recuperNotificheRichiesta(@PathVariable("idRichiesta") String idRichiesta) {
		return service.recuperNotificheRichiesta(idRichiesta);
	}
}