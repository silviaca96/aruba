package it.aruba.core;

public class ErrorResponse {
	private int stato;
	private String descStato;
	private String message;

	public ErrorResponse() {
	}

	public ErrorResponse(int stato, String descStato, String message) {
		super();
		this.stato = stato;
		this.descStato = descStato;
		this.message = message;
	}

	public int getStato() {
		return stato;
	}

	public void setStato(int stato) {
		this.stato = stato;
	}

	public String getDescStato() {
		return descStato;
	}

	public void setDescStato(String descStato) {
		this.descStato = descStato;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	@Override
	public String toString() {
		return "ErrorResponse [stato=" + stato + ", descStato=" + descStato + ", message=" + message + "]";
	}
	

}
