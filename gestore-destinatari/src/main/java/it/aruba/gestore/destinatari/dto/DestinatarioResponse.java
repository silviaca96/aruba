package it.aruba.gestore.destinatari.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class DestinatarioResponse {
	private String id;
	private String email;
	private boolean attivo;
}
