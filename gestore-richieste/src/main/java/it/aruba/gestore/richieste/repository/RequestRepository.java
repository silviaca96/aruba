package it.aruba.gestore.richieste.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import it.aruba.gestore.richieste.entity.Richiesta;

@Repository
public interface RequestRepository extends MongoRepository<Richiesta,Long> {

	Optional<Richiesta> findById(String id);
}
