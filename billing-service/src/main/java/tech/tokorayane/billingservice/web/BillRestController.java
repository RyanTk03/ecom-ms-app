package tech.tokorayane.billingservice.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.tokorayane.billingservice.entities.Bill;
import tech.tokorayane.billingservice.feign.CustomerServiceRestClient;
import tech.tokorayane.billingservice.feign.InventoryServiceRestClient;
import tech.tokorayane.billingservice.models.Customer;
import tech.tokorayane.billingservice.models.Product;
import tech.tokorayane.billingservice.repositories.BillRepository;

@RestController
@RequestMapping("/api")
public class BillRestController {

    private final BillRepository billRepository;
    private final CustomerServiceRestClient customerServiceRestClient;
    private final InventoryServiceRestClient inventoryServiceRestClient;

    BillRestController(BillRepository billRepository, CustomerServiceRestClient customerServiceRestClient, InventoryServiceRestClient inventoryServiceRestClient) {
        this.billRepository = billRepository;
        this.customerServiceRestClient = customerServiceRestClient;
        this.inventoryServiceRestClient = inventoryServiceRestClient;
    }

    @GetMapping("/bills/{id}")
    public Bill getBillById(@PathVariable Long id) {
        Bill bill = this.billRepository.findById(id).orElseThrow(() -> new RuntimeException(String.format("Bill %d not found", id)));
        Customer customer = this.customerServiceRestClient.findCustomerById(bill.getCustomerId());
        bill.setCustomer(customer);
        bill.getProductItems().forEach(productItem -> {
            Product product = inventoryServiceRestClient.getProduct(productItem.getProductId());
            productItem.setProduct(product);
        });

        return bill;
    }
}
