package mx.edu.uacm.LiterAlura;

import mx.edu.uacm.LiterAlura.principal.Principal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LiterAluraApplication {
	public static void main(String[] args) {
		var context = SpringApplication.run(LiterAluraApplication.class, args);

		// Verificación explícita de beans
		Principal principal = context.getBean(Principal.class);
		System.out.println("Verificación: Principal cargado? " + (principal != null));
	}

    @Bean
	public CommandLineRunner commandLineRunner(Principal principal) {
		return args -> {
			System.out.println("Iniciando menú principal...");
			principal.muestraElMenu();
		};
	}
}
