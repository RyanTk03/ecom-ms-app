package tech.tokorayane.billingservice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import tech.tokorayane.billingservice.entities.Bill;
import tech.tokorayane.billingservice.entities.ProductItem;
import tech.tokorayane.billingservice.repositories.BillRepository;
import tech.tokorayane.billingservice.repositories.ProductItemRepository;

import java.util.Date;
import java.util.List;
import java.util.Random;

@SpringBootApplication
@EnableFeignClients
public class BillingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BillingServiceApplication.class, args);
    }

    @Bean
    public CommandLineRunner start(BillRepository billRepository, ProductItemRepository productItemRepository) {
        return args -> {
            List<Long> customerIds = List.of(1L, 2L, 3L);
            List<String> productIds = List.of("d5464562-ec5c-481a-ac41-dead888ff510", "8a5d8a09-b6f6-460b-9db9-f2cd2c1c523f");

            customerIds.forEach(customerId -> {
                Bill bill = billRepository.save(Bill.builder().billingDate(new Date()).customerId(customerId).build());

                productIds.forEach(productId -> {
                    ProductItem productItem = new ProductItem();
                    productItem.setProductId(productId);
                    productItem.setPrice(1000 * Math.random() * 600);
                    productItem.setQuantity(1 + new Random().nextInt(20));
                    productItem.setBill(bill);

                    productItemRepository.save(productItem);
                });
            });
        };
    }
}
