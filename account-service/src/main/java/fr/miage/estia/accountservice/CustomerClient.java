package fr.miage.estia.accountservice;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "CUSTOMER-SERVICE")
public interface CustomerClient {

    @GetMapping("/customers")
    @CircuitBreaker(name = "customers", fallbackMethod = "getDefaultCustomers")
    List<Customer> getCustomers();

    @GetMapping("/customers/{id}")
    @CircuitBreaker(name = "customer", fallbackMethod = "getDefaultCustomer")
    Customer getCustomerById(@PathVariable Long id);

    default List<Customer> getDefaultCustomers(Exception e)
    {
        return List.of();
    }

    default Customer getDefaultCustomer(Long id, Exception e)
    {
        return Customer.builder()
                .id(id)
                .firstname("Not available")
                .lastname("Not available")
                .email("Not available")
                .build();
    }
}
