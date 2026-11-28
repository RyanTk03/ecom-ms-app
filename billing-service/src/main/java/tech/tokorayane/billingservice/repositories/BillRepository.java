package tech.tokorayane.billingservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tech.tokorayane.billingservice.entities.Bill;

public interface BillRepository extends JpaRepository<Bill, Long> {
}
