package it.aruba.gestore.notifiche.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.aruba.gestore.notifiche.entity.Notifica;
import it.aruba.gestore.notifiche.repository.NotificationRepository;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;

@Service
@Slf4j
public class NotificheServiceImpl implements NotificheService{

	@Autowired
	private NotificationRepository notificationRepository;


	@Override
	public Flux<Notifica> recuperNotificheRichiesta(String idRichiesta) {
		return notificationRepository.findByIdRichiesta(idRichiesta);
	
	}
}
