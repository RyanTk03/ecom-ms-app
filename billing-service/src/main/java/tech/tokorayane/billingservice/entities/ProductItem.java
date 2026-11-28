package tech.tokorayane.billingservice.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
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
    private double price;
    @ManyToOne
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Bill bill;
    @Transient
    private Product product;
}
