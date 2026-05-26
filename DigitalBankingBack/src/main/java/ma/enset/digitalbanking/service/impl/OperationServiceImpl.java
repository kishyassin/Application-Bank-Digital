package ma.enset.digitalbanking.service.impl;

import lombok.RequiredArgsConstructor;
import ma.enset.digitalbanking.dto.AccountHistoryDTO;
import ma.enset.digitalbanking.dto.OperationDTO;
import ma.enset.digitalbanking.exception.BankAccountNotFoundException;
import ma.enset.digitalbanking.exception.InsufficientBalanceException;
import ma.enset.digitalbanking.exception.OperationNotFoundException;
import ma.enset.digitalbanking.mappers.OperationMapper;
import ma.enset.digitalbanking.model.BankAccount;
import ma.enset.digitalbanking.model.Operation;
import ma.enset.digitalbanking.model.enumeration.OperationType;
import ma.enset.digitalbanking.repository.BankAccountRepository;
import ma.enset.digitalbanking.repository.OperationRepository;
import ma.enset.digitalbanking.service.OperationService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class OperationServiceImpl implements OperationService {

    private final OperationRepository operationRepository;
    private final BankAccountRepository bankAccountRepository;
    private final OperationMapper operationMapper;

    @Override
    @Tool(name = "get_account_operations", description = "Get all operations for a given bank account ID")
    public List<OperationDTO> getOperationsByAccountId(String accountId) {
        BankAccount bankAccount = bankAccountRepository.findById(accountId)
                .orElseThrow(() -> new BankAccountNotFoundException("account with id " + accountId + " not found"));
        return bankAccount.getOperationList().stream().map(operationMapper::operationToOperationDTO).toList();
    }

    @Override
    @Tool(name = "get_operation_by_id", description = "Get an operation by its ID")
    public OperationDTO getOperationById(long id) {
        Operation operation = operationRepository.findById(id)
                .orElseThrow(() -> new OperationNotFoundException("Operation with id "+ id + " not found"));
        return operationMapper.operationToOperationDTO(operation);
    }

    @Override
    @Tool(name = "credit_account", description = "Credit a bank account with a certain amount")
    public void credit(String accountId, double amount, String description) {
        BankAccount bankAccount = bankAccountRepository.findById(accountId)
                .orElseThrow(() -> new BankAccountNotFoundException("account with id "+ accountId + " not found"));
        Operation operation = Operation.builder()
                .bankAccount(bankAccount)
                .description(description)
                .date(LocalDateTime.now())
                .operationType(OperationType.CREDIT)
                .amount(amount)
                .build();
        bankAccount.getOperationList().add(operationRepository.save(operation));
        bankAccount.setBalance(bankAccount.getBalance() + amount);
        bankAccountRepository.save(bankAccount);
    }

    @Override
    @Tool(name = "transfer_money", description = "Transfer money from one account to another")
    public void transfer(String accountIdSource, String accountIdDestination, double amount) {
        debit(accountIdSource, amount, "transfer to "+ accountIdDestination);
        credit(accountIdDestination, amount, "transfer from "+ accountIdSource);
    }

    @Override
    @Tool(name = "debit_account", description = "Debit a bank account with a certain amount")
    public void debit(String accountId, double amount, String description)  {
        BankAccount bankAccount = bankAccountRepository.findById(accountId)
                .orElseThrow(() -> new BankAccountNotFoundException("account with id "+ accountId + " not found"));
        if (bankAccount.getBalance() < amount) throw new InsufficientBalanceException("insufficient balance");
        Operation operation = Operation.builder()
                .bankAccount(bankAccount)
                .description(description)
                .date(LocalDateTime.now())
                .operationType(OperationType.DEBIT)
                .amount(amount)
                .build();
        bankAccount.getOperationList().add(operationRepository.save(operation));
        bankAccount.setBalance(bankAccount.getBalance() - amount);
        bankAccountRepository.save(bankAccount);
    }

    @Override
    @Tool(name = "get_account_history", description = "Get the paginated history of a bank account")
    public AccountHistoryDTO getAccountHistory(String id, int page, int size) {
        BankAccount bankAccount = bankAccountRepository.findById(id)
                .orElseThrow(() -> new BankAccountNotFoundException("account with id " + id + " not found"));
        Page<Operation> operationPage = operationRepository.findOperationsByBankAccountIdOrderByDateDesc(id, PageRequest.of(page, size));
        List<Operation> operations = operationPage.getContent();
        AccountHistoryDTO accountHistoryDTO = new AccountHistoryDTO();
        accountHistoryDTO.setAccountId(id);
        accountHistoryDTO.setBalance(bankAccount.getBalance());
        accountHistoryDTO.setOperationDTOList(
                operations.stream().map((operationMapper::operationToOperationDTO)).toList()
        );
        accountHistoryDTO.setPageSize(operationPage.getSize());
        accountHistoryDTO.setTotalPages(operationPage.getTotalPages());
        accountHistoryDTO.setCurrentPage(operationPage.getNumber());

        return accountHistoryDTO;
    }
}
