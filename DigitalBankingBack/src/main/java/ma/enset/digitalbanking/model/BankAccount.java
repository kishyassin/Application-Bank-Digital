package ma.enset.digitalbanking.model;

import jakarta.persistence.*;
import lombok.*;
import ma.enset.digitalbanking.model.enumeration.AccountStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Builder @AllArgsConstructor @NoArgsConstructor
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "type", length = 4)
@ToString
public class BankAccount {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private LocalDateTime createdAt;
    private double balance;
    @Enumerated(value = EnumType.STRING)
    private AccountStatus accStatus;
    private String currency;

    @ManyToOne
    private Customer customer;
    @OneToMany(mappedBy = "bankAccount", fetch = FetchType.LAZY)
    private List<Operation> operationList = new ArrayList<>();

}
