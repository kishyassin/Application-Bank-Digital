package ma.enset.digitalbanking.dto;

import jakarta.persistence.*;
import lombok.Data;
import ma.enset.digitalbanking.model.enumeration.AccountStatus;

import java.time.LocalDateTime;

@Data
public class BankAccountDTO {
    private String id;
    private LocalDateTime createdAt;
    private double balance;
    @Enumerated(value = EnumType.STRING)
    private AccountStatus accStatus;
    private String currency;
    private CustomerDTO customerDTO;
    private String type;
}