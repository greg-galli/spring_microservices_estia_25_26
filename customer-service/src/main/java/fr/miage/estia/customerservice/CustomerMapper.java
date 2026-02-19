package fr.miage.estia.customerservice;

import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    Customer customerDtoToCustomerEntity(CustomerDTO customerDTO);
    List<Customer> customerDtoListToCustomerEntityList(List<CustomerDTO> customerDTOList);
    CustomerDTO customerEntityToCustomerDTO(Customer customer);
    List<CustomerDTO> customerEntityListToCustomerDTOList(List<Customer> customerList);

}
