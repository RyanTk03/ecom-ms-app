package tech.tokorayane.customerservice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import tech.tokorayane.customerservice.entities.Customer;
import tech.tokorayane.customerservice.repositories.CustomerRepository;

@SpringBootApplication
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(CustomerRepository customerRepository) {
        return args -> {
            customerRepository.save(Customer.builder().name("Ryn").email("ryn@mail.com").build());
            customerRepository.save(Customer.builder().name("Ryan").email("ryan@email.com").build());
        };
    }
}
