package fr.miage.estia.customerservice;


import java.util.List;

public interface CustomerService {
    List<CustomerDTO> getAllCustomers();
    CustomerDTO getCustomerById(Long id);
    CustomerDTO save(CustomerDTO customerDTO);
    List<CustomerDTO> saveAll(List<CustomerDTO> customerDTO);
    void deleteById(Long id);
}
