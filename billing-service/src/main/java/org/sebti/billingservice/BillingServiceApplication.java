package org.sebti.billingservice;

import org.sebti.billingservice.entities.Bill;
import org.sebti.billingservice.entities.ProductItem;
import org.sebti.billingservice.feign.CustomerRestClient;
import org.sebti.billingservice.feign.ProductRestClient;
import org.sebti.billingservice.model.Customer;
import org.sebti.billingservice.model.Product;
import org.sebti.billingservice.repository.BillRepository;
import org.sebti.billingservice.repository.ProductItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Collections;
import java.util.Collection;
import java.util.Date;
import java.util.Random;

@SpringBootApplication
@EnableFeignClients
public class BillingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BillingServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner(BillRepository  billRepository,
                                        ProductItemRepository productItemRepository,
                                        CustomerRestClient customerRestClient,
                                        ProductRestClient productRestClient){

        return args -> {
            try {
                Collection<Customer> customers = customerRestClient.getAllCustomers().getContent();
                Collection<Product> products = productRestClient.getAllProducts().getContent();

                customers.forEach(customer -> {
                    Bill bill = Bill.builder()
                            .billingDate(new Date())
                            .customerId(customer.getId())
                            .build();
                    billRepository.save(bill);
                    products.forEach(product -> {
                        ProductItem productItem = ProductItem.builder()
                                .bill(bill)
                                .productId(product.getId())
                                .quantity(1+new Random().nextInt(10))
                                .unitPrice(product.getPrice())
                                .build();
                        productItemRepository.save(productItem);
                    });
                });
            } catch (Exception e) {
                System.err.println("Impossible d'initialiser les données de billing au démarrage : " + e.getMessage());
            }
        };
    }

}
