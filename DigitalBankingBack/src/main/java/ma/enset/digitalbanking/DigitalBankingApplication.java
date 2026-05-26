package ma.enset.digitalbanking;

import ma.enset.digitalbanking.dto.BankAccountDTO;
import ma.enset.digitalbanking.mappers.CustomerMapper;
import ma.enset.digitalbanking.model.Customer;
import ma.enset.digitalbanking.model.User;
import ma.enset.digitalbanking.repository.UserRepository;
import ma.enset.digitalbanking.service.BankAccountService;
import ma.enset.digitalbanking.service.CustomerService;
import ma.enset.digitalbanking.service.OperationService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@SpringBootApplication
public class DigitalBankingApplication {

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);

    public static void main(String[] args) {
        SpringApplication.run(DigitalBankingApplication.class, args);
    }

    @Bean
    CommandLineRunner runner(
            CustomerService customerService,
            BankAccountService bankAccountService,
            CustomerMapper customerMapper,
            OperationService operationService,
            UserRepository userRepository
    ) {
        return args -> {
            User admin = new User();
            admin.setName("admin");
            admin.setRole("ADMIN");
            admin.setPassword(passwordEncoder.encode("password123"));
            userRepository.save(admin);

            List.of("yassine", "omar", "khalil")
                    .forEach(name -> {
                        Customer customer = new Customer();
                        customer.setName(name);
                        customer.setPassword("password123");
                        customerService.saveCustomer(customerMapper.fromCustomerToCustomerDTO(customer));
                    });

            customerService.findAllCustomers().forEach(customer -> {
                bankAccountService.createCurrentAccount(customer.getId(), Math.random() * 30000, 200);
                bankAccountService.createSavingAccount(customer.getId(), Math.random() * 30000, 0);
            });

            for (BankAccountDTO accountDTO : bankAccountService.getAllAccounts()) {
                operationService.credit(accountDTO.getId(), 500, "credit");
                operationService.debit(accountDTO.getId(), 0, "debit");
            }
        };
    }
}
