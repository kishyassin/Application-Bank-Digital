package ma.enset.digitalbanking.dto;

import lombok.Data;
import ma.enset.digitalbanking.model.enumeration.OperationType;

import java.time.LocalDateTime;

@Data
public class OperationDTO {
    private Long id;
    private LocalDateTime date;
    private double amount;
    private OperationType operationType;
    private String description;
}
