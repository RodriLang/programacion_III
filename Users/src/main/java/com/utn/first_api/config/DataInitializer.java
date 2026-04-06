package com.utn.first_api.config;


import com.utn.first_api.models.User;
import com.utn.first_api.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    public CommandLineRunner initDatabase(UserRepository repository) {
        return args -> {
            System.out.println("Iniciando carga de usuarios en H2...");

            repository.save(new User(null, "Usuario 1", "user1@mail.com", "admin123"));
            repository.save(new User(null, "Usuario 2", "user2@cakes.com", "pass2026"));
            repository.save(new User(null, "Usuario 3", "user3@estudiante.com", "pass123"));

            System.out.println("Carga finalizada. Usuarios disponibles en la base de datos.");
        };
    }
}