package fr.miage.estia.customerservice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CustomerService customerService) {
        return args -> {
            List<CustomerDTO> customerDTOS = List.of(
                    CustomerDTO.builder()
                            .firstname("Alice")
                            .lastname("Toto")
                            .email("a.t@uca.fr")
                            .build(),
                    CustomerDTO.builder()
                            .firstname("Bob")
                            .lastname("Tata")
                            .email("b.t@uca.fr")
                            .build(),
                    CustomerDTO.builder()
                            .firstname("Charly")
                            .lastname("Tutu")
                            .email("c.t@uca.fr")
                            .build()
            );
            customerService.saveAll(customerDTOS);
        };
    }

}
