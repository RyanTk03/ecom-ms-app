package tech.tokorayane.billingservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tech.tokorayane.billingservice.entities.ProductItem;

import java.util.List;

public interface ProductItemRepository extends JpaRepository<ProductItem, Long> {
    List<ProductItem> findByBillId(Long billId);
}
