package it.aruba.gestore.notifiche.service;

import java.time.Instant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import it.aruba.gestore.notifiche.entity.Notifica;
import it.aruba.core.EventoRichiesta;
import it.aruba.gestore.notifiche.repository.NotificationRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@KafkaListener(topics="evento-richiesta-topic")
public class NotificheService {

	private static final Logger log = LoggerFactory.getLogger(NotificheService.class);
	@Autowired
	private NotificationRepository notificationRepository;

	@KafkaHandler
	public void eventoRichiestaListener( EventoRichiesta evento) {
		log.info("Evento: " + evento.getIdRichiesta());
		Mono<Notifica> notifica = notificationRepository.save(Notifica.builder().idRichiesta(evento.getIdRichiesta()).stato(evento.getStato()).dataNotifica(evento.getTimestamp()).dataNotifica(Instant.now()).build());
		log.info("Nuova notifica: " + notifica.block().getId() );
		}

	public Flux<Notifica> recuperNotificheRichiesta(String idRichiesta) {
		return notificationRepository.findByIdRichiesta(idRichiesta);

		
	}
}
