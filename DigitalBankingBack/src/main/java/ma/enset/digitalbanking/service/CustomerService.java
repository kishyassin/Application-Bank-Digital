package ma.enset.digitalbanking.service;

import ma.enset.digitalbanking.dto.CustomerDTO;

import java.util.List;

public interface CustomerService {
    CustomerDTO saveCustomer(CustomerDTO customer);
    void deleteCustomer(String id);
    CustomerDTO findById(String id);
    List<CustomerDTO> findAllCustomers();
    List<CustomerDTO> findCustomerByName(String name);

    CustomerDTO updateCustomer(CustomerDTO customer);

    List<CustomerDTO> findCustomerByKeyword(String keyword);
}
