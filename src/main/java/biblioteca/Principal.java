package biblioteca;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import biblioteca.ui.MenuBiblioteca;

@SpringBootApplication
public class Principal {

    public static void main(String[] args) {
        ConfigurableApplicationContext contexto = SpringApplication.run(Principal.class, args);
        contexto.close();
    }

    @Bean
    @Profile("!teste")
    public CommandLineRunner iniciarMenu(MenuBiblioteca menu) {
        return args -> menu.executar();
    }
}