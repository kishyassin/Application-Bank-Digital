package ma.enset.digitalbanking.service.impl;

import lombok.RequiredArgsConstructor;
import ma.enset.digitalbanking.dto.CustomerDTO;
import ma.enset.digitalbanking.exception.CustomerNotFoundException;
import ma.enset.digitalbanking.mappers.CustomerMapper;
import ma.enset.digitalbanking.model.Customer;
import ma.enset.digitalbanking.model.enumeration.CustomerStatus;
import ma.enset.digitalbanking.repository.CustomerRepository;
import ma.enset.digitalbanking.service.CustomerService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);

    @Override
    @Tool(name = "save_customer", description = "Save a new customer")
    public CustomerDTO saveCustomer(CustomerDTO customer) {
        customer.setPassword(passwordEncoder.encode(customer.getPassword()));
        customer.setRole("CUSTOMER");
        return customerMapper.fromCustomerToCustomerDTO(customerRepository.save(customerMapper.fromCustomerDTOToCustomer(customer)));
    }

    @Override
    @Tool(name = "find_customer_by_id", description = "Find a customer by their ID")
    public CustomerDTO findById(String id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("customer with id " + id + " not found"));
        return customerMapper.fromCustomerToCustomerDTO(customer);
    }

    @Override
    @Tool(name = "find_all_customers", description = "Find all active customers")
    public List<CustomerDTO> findAllCustomers() {
        List<Customer> customers = customerRepository.findCustomersByCustomerStatus(CustomerStatus.ACTIVE);
        return customers.stream().map(customerMapper::fromCustomerToCustomerDTO).toList();
    }

    @Override
    @Tool(name = "find_customer_by_name", description = "Find customers by their name")
    public List<CustomerDTO> findCustomerByName(String name) {
        List<Customer> customers = customerRepository.findCustomersByName(name);
        return customers.stream().map(customerMapper::fromCustomerToCustomerDTO).toList();
    }

    @Override
    @Tool(name = "update_customer", description = "Update an existing customer")
    public CustomerDTO updateCustomer(CustomerDTO customer) {
        return customerMapper.fromCustomerToCustomerDTO(customerRepository.save(customerMapper.fromCustomerDTOToCustomer(customer)));
    }

    @Override
    @Tool(name = "find_customer_by_keyword", description = "Search for customers by a keyword")
    public List<CustomerDTO> findCustomerByKeyword(String keyword) {
        List<Customer> customers = customerRepository.searchCustomerByKeyword(keyword);
        return customers.stream().map(customerMapper::fromCustomerToCustomerDTO).toList();
    }

    @Override
    @Tool(name = "delete_customer", description = "Delete a customer by their ID (soft delete)")
    public void deleteCustomer(String id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("customer with id " + id + " not found"));
        customer.setCustomerStatus(CustomerStatus.DELETED);
        customerRepository.save(customer);
    }
}
