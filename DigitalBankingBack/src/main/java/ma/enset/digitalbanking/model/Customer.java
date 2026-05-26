package ma.enset.digitalbanking.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.digitalbanking.model.enumeration.CustomerStatus;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data @Builder @NoArgsConstructor @AllArgsConstructor
@DiscriminatorValue("CUSTOMER")
public class Customer extends User {
    private String email;
    @Enumerated(value = EnumType.STRING)
    private CustomerStatus customerStatus = CustomerStatus.ACTIVE;
    @OneToMany(mappedBy = "customer")
    private List<BankAccount> bankAccountList = new ArrayList<>();
}
