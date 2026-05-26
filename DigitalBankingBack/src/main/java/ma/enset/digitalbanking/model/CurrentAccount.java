package ma.enset.digitalbanking.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@AllArgsConstructor @NoArgsConstructor
@DiscriminatorValue("CC")
@Data
@ToString
public class CurrentAccount extends BankAccount{
    private double overDraft;
}
