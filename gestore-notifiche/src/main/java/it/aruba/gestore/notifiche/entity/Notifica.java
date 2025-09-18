package it.aruba.gestore.notifiche.entity;

import java.time.Instant;
import java.time.LocalDate;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "notiifiche")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notifica {
	@Id
	private String id;
	private String idRichiesta;
	private String stato;
	private Instant dataNotifica;
	private Instant timestamp;

}
