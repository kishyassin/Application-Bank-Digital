package ma.enset.digitalbanking.repository;

import ma.enset.digitalbanking.model.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BankAccountRepository extends JpaRepository<BankAccount, String> {
    List<BankAccount> findBankAccountsByCustomerId(String id);
}
