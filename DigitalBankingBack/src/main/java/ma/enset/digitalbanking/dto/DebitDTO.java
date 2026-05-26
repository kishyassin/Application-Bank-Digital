package ma.enset.digitalbanking.dto;

import lombok.Data;
import org.springframework.web.bind.annotation.RequestParam;

@Data
public class DebitDTO {
    private String accountId;
    private double amount;
    private String description;
}
