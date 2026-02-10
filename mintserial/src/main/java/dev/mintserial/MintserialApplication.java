package dev.mintserial;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class MintserialApplication {

	public static void main(String[] args) {
		SpringApplication.run(MintserialApplication.class, args);
	}

}
