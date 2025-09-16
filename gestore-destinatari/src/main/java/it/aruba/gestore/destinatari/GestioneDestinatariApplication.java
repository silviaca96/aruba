package it.aruba.gestore.destinatari;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import it.aruba.gestore.destinatari.dto.DestinatarioRequest;
import it.aruba.gestore.destinatari.service.DestinatarioService;

@SpringBootApplication
public class GestioneDestinatariApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestioneDestinatariApplication.class, args);
	}

	@Bean
    CommandLineRunner inizializzazioneDestinatari(DestinatarioService service) {
        return args -> {
            DestinatarioRequest d1 = new DestinatarioRequest();
            
            d1.setEmail("mario.rossi@example.com");
            service.crea(d1);

            DestinatarioRequest d2 = new DestinatarioRequest();
            d2.setEmail("anna.bianchi@example.com");
            service.crea(d2);

        };
    
}
}
