package ma.enset.digitalbanking.service;

import ma.enset.digitalbanking.dto.AccountHistoryDTO;
import ma.enset.digitalbanking.dto.OperationDTO;

import java.util.List;

public interface OperationService {

    List<OperationDTO> getOperationsByAccountId(String accountId);
    OperationDTO getOperationById(long id);

    void credit(String accountId, double amount, String description);

    void transfer(String accountIdSource, String accountIdDestination, double amount);

    void debit(String accountId, double amount, String description);

    AccountHistoryDTO getAccountHistory(String id, int page, int size);
}
