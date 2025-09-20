package it.aruba.gestore.richieste.enums;

public enum StatoRichiesta {

	IN_ATTESA(0, "IN ATTESTA", false), IN_ELABORAZIONE(1, "IN ELABORAZIONE", false), COMPLETATA(2, "COMPLETATA", true),
	FALLITA(3, "FALLITA", true);

	private int codice;
	private String desCodice;
	private boolean statoFinale;

	private StatoRichiesta(int codice, String desCodice, boolean statoFinale) {
		this.codice = codice;
		this.desCodice = desCodice;
		this.statoFinale = statoFinale;

	}

	public int getCodice() {
		return codice;
	}

	public void setCodice(int codice) {
		this.codice = codice;
	}

	public String getDesCodice() {
		return desCodice;
	}

	public void setDesCodice(String desCodice) {
		this.desCodice = desCodice;
	}

	public boolean isStatoFinale() {
		return statoFinale;
	}

	public void setStatoFinale(boolean statoFinale) {
		this.statoFinale = statoFinale;
	}
	
	public static String getDescrizioneByCodice(int codice) {
        for (StatoRichiesta stato : StatoRichiesta.values()) {
            if (stato.getCodice() == codice) {
                return stato.getDesCodice();
            }
        }
        return null; 
        }
	
	public static boolean isStatoFinaleByCodice(int codice) {
        for (StatoRichiesta stato : StatoRichiesta.values()) {
            if (stato.getCodice() == codice) {
                return stato.isStatoFinale();
            }
        }
        return false;
    }

}
