package fr.miage.estia.customerservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Autowired
    public CustomerServiceImpl(CustomerRepository customerRepository, CustomerMapper customerMapper) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }

    @Override
    public List<CustomerDTO> getAllCustomers() {
        return customerMapper.customerEntityListToCustomerDTOList(customerRepository.findAll());
    }

    @Override
    public CustomerDTO getCustomerById(Long id) {
        Optional<Customer> customerOptional = customerRepository.findById(id);
        if (customerOptional.isPresent())
            return customerMapper.customerEntityToCustomerDTO(customerOptional.get());
        return null;
    }

    @Override
    public CustomerDTO save(CustomerDTO customerDTO) {
        return customerMapper.customerEntityToCustomerDTO(customerRepository.save(customerMapper.customerDtoToCustomerEntity(customerDTO)));
    }

    @Override
    public List<CustomerDTO> saveAll(List<CustomerDTO> customerDTOList) {
        return customerMapper.customerEntityListToCustomerDTOList(customerRepository.saveAll(customerMapper.customerDtoListToCustomerEntityList(customerDTOList)));
    }


    @Override
    public void deleteById(Long id) {
        customerRepository.deleteById(id);
    }
}
