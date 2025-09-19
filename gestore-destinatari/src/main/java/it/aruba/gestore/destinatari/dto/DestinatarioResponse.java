package it.aruba.gestore.destinatari.dto;

import lombok.Builder;
import lombok.Data;
import lombok.ToString;

@Builder
@Data
@ToString
public class DestinatarioResponse {
	private String id;
	private String email;
	private boolean attivo;
}
