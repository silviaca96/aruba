package it.aruba.gestore.richieste.dto;

import java.time.Instant;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RichiestaResponse {
	private String id;
	private String tipologiaInvio;
	private StatoDTO stato;
	private Instant dataCreazione;
	private Instant dataAggiornamento;
	private List<DestinatarioDTO> destinatari;
	private List<DocumentoDTO> documenti;

	@Data
	@Builder
	@NoArgsConstructor
	@AllArgsConstructor
	public static class DestinatarioDTO {
		private String id;
		private String email;
		private boolean attivo;
	}
	
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class StatoDTO { 
        private int codice;
        private String desc;
        private boolean isStatoFinale;
    }

	@Data
	@Builder
	@NoArgsConstructor
	@AllArgsConstructor
	public static class DocumentoDTO {
		private String nomeFile;
		private String tipo;
		private String path;
	}
}