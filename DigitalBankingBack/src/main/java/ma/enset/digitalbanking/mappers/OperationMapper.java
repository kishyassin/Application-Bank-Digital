package ma.enset.digitalbanking.mappers;

import ma.enset.digitalbanking.dto.OperationDTO;
import ma.enset.digitalbanking.model.Operation;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class OperationMapper {

    public OperationDTO operationToOperationDTO(Operation operation) {
        OperationDTO operationDTO = new OperationDTO();
        BeanUtils.copyProperties(operation, operationDTO);
        return operationDTO;
    }

    public Operation operationDTOToOperation(OperationDTO operationDTO) {
        Operation operation = new Operation();
        BeanUtils.copyProperties(operationDTO, operation);
        return operation;
    }


}
