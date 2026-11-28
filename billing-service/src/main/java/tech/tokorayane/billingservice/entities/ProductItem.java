package tech.tokorayane.billingservice.entities;

import jakarta.persistence.*;
import lombok.*;
import tech.tokorayane.billingservice.models.Product;

@Entity
@AllArgsConstructor @NoArgsConstructor
@Getter @Setter @Builder
public class ProductItem {
    @Id @GeneratedValue
    private Long id;
    private String productId;
    private int quantity;
    @ManyToOne
    private Bill bill;
    @Transient
    private Product product;
}
