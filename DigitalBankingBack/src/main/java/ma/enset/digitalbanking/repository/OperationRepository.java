package ma.enset.digitalbanking.repository;

import ma.enset.digitalbanking.model.Operation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OperationRepository extends JpaRepository<Operation, Long> {
    Page<Operation> findOperationsByBankAccountIdOrderByDateDesc(String bankAccountId, Pageable pageable);
}
