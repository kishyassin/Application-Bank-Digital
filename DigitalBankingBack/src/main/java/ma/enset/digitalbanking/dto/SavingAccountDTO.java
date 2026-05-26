package ma.enset.digitalbanking.dto;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;
import ma.enset.digitalbanking.model.enumeration.AccountStatus;

import java.time.LocalDateTime;

@Data
public class SavingAccountDTO extends BankAccountDTO{
    private double interestRate;
}
