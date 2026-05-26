package ma.enset.digitalbanking.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.enset.digitalbanking.dto.*;
import ma.enset.digitalbanking.exception.BankAccountNotFoundException;
import ma.enset.digitalbanking.exception.CustomerNotFoundException;
import ma.enset.digitalbanking.mappers.BankMapper;
import ma.enset.digitalbanking.model.*;
import ma.enset.digitalbanking.model.enumeration.AccountStatus;
import ma.enset.digitalbanking.repository.BankAccountRepository;
import ma.enset.digitalbanking.repository.CustomerRepository;
import ma.enset.digitalbanking.service.BankAccountService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BankAccountServiceImpl implements BankAccountService {
    private final BankAccountRepository bankAccountRepository;
    private final CustomerRepository customerRepository;
    private final BankMapper bankMapper;

    @Override
    @Tool(name = "create_current_account", description = "Create a new current account for a customer")
    public CurrentAccountDTO createCurrentAccount(String customerId, double initialBalance, double overDraft) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException("customer with id " + customerId + " not found"));
        CurrentAccountDTO currentAccountDTO = new CurrentAccountDTO();
        currentAccountDTO.setOverDraft(overDraft);
        currentAccountDTO.setBalance(initialBalance);
        currentAccountDTO.setCreatedAt(LocalDateTime.now());
        currentAccountDTO.setAccStatus(AccountStatus.CREATED);
        currentAccountDTO.setCurrency("DH");
        CurrentAccount currentAccount = bankMapper.fromCurrentAccountDTOtoCurrent(currentAccountDTO);
        currentAccount.setCustomer(customer);
        CurrentAccount createdCurrentAccount = bankAccountRepository.save(currentAccount);
        return bankMapper.fromCurrentAccountToDTO(createdCurrentAccount);
    }

    @Override
    @Tool(name = "create_saving_account", description = "Create a new saving account for a customer")
    public SavingAccountDTO createSavingAccount(String customerId, double initialBalance, double interestRate) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException("customer with id " + customerId + " not found"));
        SavingAccountDTO savingAccountDTO = new SavingAccountDTO();
        savingAccountDTO.setInterestRate(interestRate);
        savingAccountDTO.setBalance(initialBalance);
        savingAccountDTO.setCreatedAt(LocalDateTime.now());
        savingAccountDTO.setAccStatus(AccountStatus.CREATED);
        savingAccountDTO.setCurrency("DH");
        SavingAccount account = bankMapper.fromSavingAccountDTOToSaving(savingAccountDTO);
        account.setCustomer(customer);
        SavingAccount savingAccount = bankAccountRepository.save(account);
        return bankMapper.fromSavingAccountToDTO(savingAccount);
    }

    @Override
    @Tool(name = "get_bank_account", description = "Get bank account details by account ID")
    public BankAccountDTO getBankAccount(String accountId) {
        BankAccount bankAccount = bankAccountRepository.findById(accountId)
                .orElseThrow(() -> new BankAccountNotFoundException("account with id " + accountId + " not found"));
        if (bankAccount instanceof SavingAccount savingAccount) {
            return bankMapper.fromSavingAccountToDTO(savingAccount);
        } else {
            CurrentAccount currentAccount = (CurrentAccount) bankAccount;
            return bankMapper.fromCurrentAccountToDTO(currentAccount);
        }
    }

    @Override
    @Tool(name = "get_all_accounts", description = "Get all bank accounts")
    public List<BankAccountDTO> getAllAccounts() {
        List<BankAccount> bankAccountList = bankAccountRepository.findAll();
        return bankAccountList.stream().map((account) -> {
            if (account instanceof SavingAccount savingAccount) return bankMapper.fromSavingAccountToDTO(savingAccount);
            else {
                CurrentAccount currentAccount = (CurrentAccount) account;
                return bankMapper.fromCurrentAccountToDTO(currentAccount);
            }
        }).toList();
    }

    @Override
    @Tool(name = "get_customer_accounts", description = "Get all bank accounts for a given customer ID")
    public List<CustomerAccountDTO> getAccountsByCustomerId(String id) {
        List<BankAccount> bankAccountList = bankAccountRepository.findBankAccountsByCustomerId(id);
        return bankAccountList.stream().map(bankMapper::accountsToCustomerAccountDTO).toList();
    }
}
