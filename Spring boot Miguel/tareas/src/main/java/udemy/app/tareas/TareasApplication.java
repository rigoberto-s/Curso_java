package udemy.app.tareas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class TareasApplication extends SpringBootServletInitializer{

	//6:30  
	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder builder){
		return builder.sources(TareasApplication.class);
	}

	public static void main(String[] args) {
		SpringApplication.run(TareasApplication.class, args);
	}
	
}