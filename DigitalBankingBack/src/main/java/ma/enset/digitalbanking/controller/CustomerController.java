package ma.enset.digitalbanking.controller;

import lombok.RequiredArgsConstructor;
import ma.enset.digitalbanking.dto.CustomerDTO;
import ma.enset.digitalbanking.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping
    public ResponseEntity<List<CustomerDTO>> getAllCustomers(@RequestParam(name = "keyword", defaultValue = "") String keyword) {
        if (keyword.isEmpty()) {
            return new ResponseEntity<>(customerService.findAllCustomers(), HttpStatus.OK);
        }else {
            return new ResponseEntity<>(customerService.findCustomerByKeyword(keyword), HttpStatus.OK);
        }
    }

    @GetMapping("{id}")
    public ResponseEntity<CustomerDTO> getCustomerById(@PathVariable String id) {
        return new ResponseEntity<>(customerService.findById(id), HttpStatus.OK);
    }

    /*@PostMapping
    public ResponseEntity<CustomerDTO> addCustomer(@RequestBody CustomerDTO customerDTO) {
        return new ResponseEntity<>(customerService.saveCustomer(customerDTO), HttpStatus.OK);
    }*/


    @PutMapping
    public ResponseEntity<CustomerDTO> updateCustomer(@RequestBody CustomerDTO customerDTO) {
        return new ResponseEntity<>(customerService.updateCustomer(customerDTO), HttpStatus.OK);
    }

    @DeleteMapping(value = "{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable String id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }


}
