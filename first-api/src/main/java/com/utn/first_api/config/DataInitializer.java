package com.utn.first_api.config;

import com.utn.first_api.model.Product;
import com.utn.first_api.service.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(ProductService service) {
        return args -> {
            System.out.println("Cargando datos iniciales en memoria...");

            service.save(new Product(null, "Notebook", 1500.0));
            service.save(new Product(null, "Mouse", 25.0));
            service.save(new Product(null, "Monitor 24 pulgadas", 300.0));
            service.save(new Product(null, "Teclado Mecánico", 80.0));

            System.out.println("Productos cargados exitosamente.");
        };
    }
}