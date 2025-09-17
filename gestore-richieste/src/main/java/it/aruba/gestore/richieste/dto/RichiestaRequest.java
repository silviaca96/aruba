package it.aruba.gestore.richieste.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RichiestaRequest {
	private String idRichiesta;
	private Long destinatarioId;
	private String tipologiaInvio;
	private String stato;
	private List<String> documenti;
	private List<String> destinatari;

}
