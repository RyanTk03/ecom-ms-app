package tech.tokorayane.billingservice.models;

import lombok.*;

@NoArgsConstructor @AllArgsConstructor
@Getter @Setter @Builder
public class Customer {
    private Long id;
    private String name;
    private String email;
}