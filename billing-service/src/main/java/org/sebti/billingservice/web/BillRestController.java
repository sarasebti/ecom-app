package org.sebti.billingservice.web;

import org.sebti.billingservice.entities.Bill;
import org.sebti.billingservice.entities.ProductItem;
import org.sebti.billingservice.feign.CustomerRestClient;
import org.sebti.billingservice.feign.ProductRestClient;
import org.sebti.billingservice.repository.BillRepository;
import org.sebti.billingservice.repository.ProductItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class BillRestController {
    @Autowired
    private BillRepository billRepository;
    @Autowired
    private ProductItemRepository productRepository;
    @Autowired
    private CustomerRestClient customerRestClient;
    @Autowired
    private ProductRestClient productRestClient;

    @GetMapping("/")
    public ResponseEntity<Map<String, Object>> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("service", "billing-service");
        response.put("status", "running");
        response.put("endpoints", Map.of(
                "bills", "/api/bills (Spring Data REST)",
                "allBills", "/bills (Liste tous les bills)",
                "billById", "/bills/{id}",
                "fullBill", "/fullBill/{id}",
                "customerById", "/customers/{id}",
                "h2Console", "/h2-console"));
        return ResponseEntity.ok(response);
    }

    @GetMapping(path = "/bills")
    public ResponseEntity<?> getAllBills() {
        return ResponseEntity.ok(billRepository.findAll());
    }

    @GetMapping(path = "/bills/{id}")
    public ResponseEntity<?> getBill(@PathVariable Long id) {
        try {
            Bill bill = billRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Bill not found with id: " + id));

            // Charger les productItems d'abord
            bill.setProductItems(productRepository.findByBillId(bill.getId()));

            // Récupérer le customer (optionnel - ne bloque pas si échoue)
            try {
                bill.setCustomer(customerRestClient.getCustomerById(bill.getCustomerId()));
            } catch (Exception e) {
                System.err.println("Erreur lors de la récupération du customer: " + e.getMessage());
                // Continuer même si le customer n'est pas disponible
            }

            // Récupérer les produits pour chaque productItem (optionnel)
            if (bill.getProductItems() != null && !bill.getProductItems().isEmpty()) {
                bill.getProductItems().forEach(productItem -> {
                    try {
                        productItem.setProduct(productRestClient.getProductById(productItem.getProductId()));
                    } catch (Exception e) {
                        System.err.println("Erreur lors de la récupération du produit " + productItem.getProductId()
                                + ": " + e.getMessage());
                        // Continuer même si le produit n'est pas disponible
                    }
                });
            }

            return ResponseEntity.ok(bill);
        } catch (RuntimeException e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Bill not found");
            error.put("message", e.getMessage());
            error.put("billId", id);
            return ResponseEntity.status(404).body(error);
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Internal server error");
            error.put("message", e.getMessage());
            return ResponseEntity.status(500).body(error);
        }
    }

    @GetMapping(path = "/bills/fullBill/{id}")
    public ResponseEntity<Map<String, Object>> getFullBill(@PathVariable Long id) {
        return billRepository.findById(id)
                .map(bill -> {
                    Map<String, Object> response = new HashMap<>();
                    response.put("bill", bill);

                    try {
                        // Récupérer le client
                        response.put("customer", customerRestClient.getCustomerById(bill.getCustomerId()));
                    } catch (Exception e) {
                        response.put("customer", "Non disponible: " + e.getMessage());
                    }

                    // Récupérer les product items
                    try {
                        response.put("productItems", productRepository.findByBillId(bill.getId()));
                    } catch (Exception e) {
                        response.put("productItems", "Non disponible: " + e.getMessage());
                    }

                    return ResponseEntity.ok(response);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping(path = "/customers/{id}")
    public ResponseEntity<?> getCustomerById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(customerRestClient.getCustomerById(id));
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "Customer not found");
            error.put("message", e.getMessage());
            error.put("customerId", id);
            return ResponseEntity.status(404).body(error);
        }
    }
}
