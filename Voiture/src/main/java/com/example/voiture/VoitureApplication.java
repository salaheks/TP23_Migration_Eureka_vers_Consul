package com.example.voiture;

import com.example.voiture.entities.Voiture;
import com.example.voiture.repositories.VoitureRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient
public class VoitureApplication {

	public static void main(String[] args) {
		SpringApplication.run(VoitureApplication.class, args);
	}

	@Bean
	CommandLineRunner start(VoitureRepository voitureRepository) {
		return args -> {
			voitureRepository.save(new Voiture(null, "Toyota", "A 25 333", "Corolla", 1L));
			voitureRepository.save(new Voiture(null, "Renault", "B 6 3456", "Megane", 1L));
			voitureRepository.save(new Voiture(null, "Peugeot", "A 55 4444", "301", 2L));
			voitureRepository.findAll().forEach(System.out::println);
		};
	}
}
