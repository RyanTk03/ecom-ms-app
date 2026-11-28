package tech.tokorayane.billingservice.models;

import lombok.*;

@AllArgsConstructor @NoArgsConstructor
@Setter @Getter @Builder
public class Product {
    private String id;
    private String name;
    private double price;
    private int quantity;
}
