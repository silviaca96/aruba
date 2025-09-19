package it.aruba.gestore.notifiche.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.data.mongodb.repository.Tailable;

import it.aruba.gestore.notifiche.entity.Notifica;
import reactor.core.publisher.Flux;

public interface NotificationRepository extends ReactiveMongoRepository<Notifica, String> {
	@Tailable
	Flux<Notifica> findByIdRichiesta(String idRichiesta);
}
