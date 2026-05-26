package ma.enset.digitalbanking.controller;

import lombok.RequiredArgsConstructor;
import ma.enset.digitalbanking.dto.BankAccountDTO;
import ma.enset.digitalbanking.dto.CurrentAccountDTO;
import ma.enset.digitalbanking.dto.CustomerAccountDTO;
import ma.enset.digitalbanking.dto.SavingAccountDTO;
import ma.enset.digitalbanking.service.BankAccountService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/account")
@RequiredArgsConstructor
public class BankAccountController {

    private final BankAccountService bankAccountService;

    @GetMapping("{id}")
    public ResponseEntity<BankAccountDTO> getBankAccountDTO(@PathVariable String id) {
        return new ResponseEntity<>(bankAccountService.getBankAccount(id), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<BankAccountDTO>> getAllAccounts() {
        return new ResponseEntity<>(bankAccountService.getAllAccounts(), HttpStatus.OK);
    }

    @PostMapping("/currentAccount")
    public ResponseEntity<CurrentAccountDTO> createCurrentAccountDTO(String customerId, double initialBalance, double overDraft) {
        return new ResponseEntity<>(bankAccountService.createCurrentAccount(customerId, initialBalance, overDraft), HttpStatus.CREATED);
    }

    @PostMapping("/savingAccount")
    public ResponseEntity<SavingAccountDTO> createSavingAccountDTO(String customerId, double initialBalance, double interestRate) {
        return new ResponseEntity<>(bankAccountService.createSavingAccount(customerId, initialBalance, interestRate), HttpStatus.CREATED);
    }


    @GetMapping("/customer/{id}")
    public ResponseEntity<List<CustomerAccountDTO>> getAccountsByCustomerId(@PathVariable String id) {
        return new ResponseEntity<>(bankAccountService.getAccountsByCustomerId(id), HttpStatus.OK);
    }
}
