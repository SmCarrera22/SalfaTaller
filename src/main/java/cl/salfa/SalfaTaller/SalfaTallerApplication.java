package cl.salfa.SalfaTaller;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.github.cdimascio.dotenv.Dotenv;

@SpringBootApplication
public class SalfaTallerApplication {

	public static void main(String[] args) {
		Dotenv dotenv = Dotenv.configure()
					.directory("./")
					.filename(".env")
					.load();

		dotenv.entries().forEach(e ->
			System.setProperty(e.getKey(), e.getValue())
		);
		SpringApplication.run(SalfaTallerApplication.class, args);
	}
}
