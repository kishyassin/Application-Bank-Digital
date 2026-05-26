package ma.enset.digitalbanking.service;

import ma.enset.digitalbanking.dto.BankAccountDTO;
import ma.enset.digitalbanking.dto.CurrentAccountDTO;
import ma.enset.digitalbanking.dto.CustomerAccountDTO;
import ma.enset.digitalbanking.dto.SavingAccountDTO;

import java.util.List;

public interface BankAccountService {
    CurrentAccountDTO createCurrentAccount(String customerId, double initialBalance, double overDraft);
    SavingAccountDTO createSavingAccount(String customerId, double initialBalance, double interestRate);
    BankAccountDTO getBankAccount(String accountId);
    List<BankAccountDTO> getAllAccounts();

    List<CustomerAccountDTO> getAccountsByCustomerId(String id);
}
