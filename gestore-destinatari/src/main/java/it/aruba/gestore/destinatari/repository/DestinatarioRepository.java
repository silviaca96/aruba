package it.aruba.gestore.destinatari.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import it.aruba.gestore.destinatari.entity.Destinatario;

@Repository
public interface DestinatarioRepository extends JpaRepository<Destinatario, Long> {

	Destinatario findByEmail(String email);
}
