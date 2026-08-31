package practica.udemy.tareasr.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HolaMundoBean {

    @Bean
    public ClasePrueba miBean(){

        return new ClasePrueba("Clase intanciada gracias al Bean");
    }
}
