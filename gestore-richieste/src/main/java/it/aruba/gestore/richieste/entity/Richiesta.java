package it.aruba.gestore.richieste.entity;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "richieste")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Richiesta {

	@Id
	private String id;
	private String tipologiaInvio;
	private String stato;
	private LocalDate dataCreazione;
	private LocalDate dataAggiornamento;
	private List<Destinataro> destinatari;
	private List<Documento> documenti;

	@Getter
	@Setter
	@NoArgsConstructor
	@AllArgsConstructor

	public static class Destinataro {
		private String id;
		private String email;
		private boolean attivo;
	}

	@Getter
	@Setter
	@NoArgsConstructor
	@AllArgsConstructor

	public static class Documento {
		private String nomeFile;
		private String tipo;
		private String path;
	}

}
