package it.aruba.core;

import java.time.Instant;

public class EventoRichiesta {
    String idRichiesta;
    String stato;
    Instant timestamp;
    
	public EventoRichiesta() {
		super();
	}
	public EventoRichiesta(String idRichiesta, String stato, Instant timestamp) {
		super();
		this.idRichiesta = idRichiesta;
		this.stato = stato;
		this.timestamp = timestamp;
	}
	public String getIdRichiesta() {
		return idRichiesta;
	}
	public void setIdRichiesta(String idRichiesta) {
		this.idRichiesta = idRichiesta;
	}
	public String getStato() {
		return stato;
	}
	public void setStato(String stato) {
		this.stato = stato;
	}
	public Instant getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(Instant timestamp) {
		this.timestamp = timestamp;
	}
    
    
}
