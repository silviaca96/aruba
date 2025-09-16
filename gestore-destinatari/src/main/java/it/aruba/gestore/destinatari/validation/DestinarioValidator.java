package it.aruba.gestore.destinatari.validation;

import java.util.regex.Pattern;

import org.springframework.util.StringUtils;

import it.aruba.gestore.destinatari.dto.DestinatarioRequest;
import it.aruba.gestore.destinatari.exception.DestinatarioGenericException;
import it.aruba.gestore.destinatari.exception.DestinatarioNonValidoException;


public class DestinarioValidator  {

	  private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
	    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

	
	public static void validate(DestinatarioRequest destinatario) {
		if(destinatario == null) {
			throw new DestinatarioGenericException(String.format("Destinario non valido - destinatario=[%s]",destinatario ));
		}
		else if (!StringUtils.hasText(destinatario.getEmail())) {
			throw new DestinatarioNonValidoException(String.format("Email assente - email=[%s]",destinatario.getEmail() ));

		}else if (!EMAIL_PATTERN.matcher(destinatario.getEmail()).matches()) {
			throw new DestinatarioNonValidoException(String.format("Formato email non valido - email=[%s]",destinatario.getEmail() ));
		}

	}

}
