package tech.tokorayane.inventoryservice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import tech.tokorayane.inventoryservice.entities.Product;
import tech.tokorayane.inventoryservice.repositories.ProductRepository;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    @Bean
    public CommandLineRunner start(ProductRepository productRepository) {
        return args -> {
            productRepository.save(Product.builder()
                    .name("Prod-1")
                    .quantity(10)
                    .price(1200)
                    .build());
            productRepository.save(Product.builder()
                    .name("Prod-2")
                    .quantity(10)
                    .price(1200)
                    .build());
        };
    }
}
