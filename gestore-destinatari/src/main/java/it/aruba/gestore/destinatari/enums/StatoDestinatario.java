package it.aruba.gestore.destinatari.enums;

public enum StatoDestinatario {
    ATTIVO(1, "ATTIVO"),
    NON_ATTIVO(0, "NON ATTIVO");

	private final int codice;
    private final String descrizione;

    StatoDestinatario(int codice, String descrizione) {
        this.codice = codice;
        this.descrizione = descrizione;
    }

	public int getCodice() {
		return codice;
	}

	public String getDescrizione() {
		return descrizione;
	}
	
    public static StatoDestinatario fromCodice(int codice) {
        for (StatoDestinatario s : values()) {
            if (s.getCodice() == codice) {
                return s;
            }
        }
        return null;
    }

    public static String getDescrizioneByCodice(int codice) {
        return fromCodice(codice).getDescrizione();
    }
    
    
}
