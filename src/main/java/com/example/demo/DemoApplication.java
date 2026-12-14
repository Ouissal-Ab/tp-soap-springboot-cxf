package com.example.demo;

import com.example.demo.entities.Compte;
import com.example.demo.entities.TypeCompte;
import com.example.demo.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	CommandLineRunner init(CompteRepository repo) {
		return args -> {
			repo.save(new Compte(null, 1500, new Date(), TypeCompte.COURANT));
			repo.save(new Compte(null, 8000, new Date(), TypeCompte.EPARGNE));
			repo.save(new Compte(null, 300,  new Date(), TypeCompte.COURANT));
		};
	}
}