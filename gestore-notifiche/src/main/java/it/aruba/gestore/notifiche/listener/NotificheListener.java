package it.aruba.gestore.notifiche.listener;

import java.time.Instant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import it.aruba.core.EventoRichiesta;
import it.aruba.gestore.notifiche.entity.Notifica;
import it.aruba.gestore.notifiche.repository.NotificationRepository;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Component
@KafkaListener(topics="evento-richiesta-topic")
@Slf4j
public class NotificheListener {

	@Autowired
	private NotificationRepository notificationRepository;

	@KafkaHandler
	public void eventoRichiestaListener( EventoRichiesta evento) {
		log.info("Evento: " + evento.getIdRichiesta());
		Mono<Notifica> notifica = notificationRepository.save(Notifica.builder().idRichiesta(evento.getIdRichiesta()).stato(evento.getStato()).dataNotifica(evento.getTimestamp()).timestamp(Instant.now()).build());
		log.info("Nuova notifica: " + notifica.block().getId() );
		}
}
