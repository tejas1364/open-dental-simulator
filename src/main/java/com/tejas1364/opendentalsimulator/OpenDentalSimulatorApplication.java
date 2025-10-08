package com.tejas1364.opendentalsimulator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class OpenDentalSimulatorApplication {

	public static void main(String[] args) {
		SpringApplication.run(OpenDentalSimulatorApplication.class, args);
	}

}
