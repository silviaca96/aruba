package it.aruba.gestore.notifiche.service;

import it.aruba.gestore.notifiche.entity.Notifica;
import reactor.core.publisher.Flux;

public interface NotificheService {
	
	public Flux<Notifica> recuperNotificheRichiesta(String idRichiesta);
}
