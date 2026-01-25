package com.sebti.customerservice;

import com.sebti.customerservice.config.CustomerConfigPrams;
import com.sebti.customerservice.entities.Customer;
import com.sebti.customerservice.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableConfigurationProperties(CustomerConfigPrams.class)
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }



    @Bean
    CommandLineRunner commandLineRunner(CustomerRepository customerRepository) {
 return args -> {
     customerRepository.save(Customer.builder()
                     .name("Sara").email("sara@gmail.com")
             .build());
     customerRepository.save(Customer.builder()
             .name("Sofia").email("sofia@gmail.com")
             .build());
     customerRepository.save(Customer.builder()
             .name("Maroua").email("maroua@gmail.com")
             .build());
     customerRepository.findAll().forEach(c -> {
         System.out.println("================");
         System.out.println(c.getName());
         System.out.println(c.getId());
         System.out.println(c.getEmail());
         System.out.println("================");

     });
 };
    }
}
