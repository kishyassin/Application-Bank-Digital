package ma.enset.digitalbanking.controller;

import lombok.RequiredArgsConstructor;
import ma.enset.digitalbanking.dto.*;
import ma.enset.digitalbanking.service.OperationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/operation")
@RequiredArgsConstructor
public class OperationController {

    private final OperationService operationService;

    @GetMapping("/bankAccount/{id}/operations")
    public ResponseEntity<List<OperationDTO>> getAllOperation(@PathVariable String id) {
        return new ResponseEntity<>(operationService.getOperationsByAccountId(id), HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<OperationDTO> getOperation(@PathVariable long id) {
        return new ResponseEntity<>(operationService.getOperationById(id), HttpStatus.OK);
    }

    @PostMapping("/debit")
    public ResponseEntity<Void> debit(@RequestBody DebitDTO debitDTO) {
        operationService.debit(debitDTO.getAccountId(), debitDTO.getAmount(), debitDTO.getDescription());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/credit")
    public ResponseEntity<Void> credit(@RequestBody CreditDTO creditDTO) {
        operationService.credit(creditDTO.getAccountId(), creditDTO.getAmount(), creditDTO.getDescription());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/transfer")
    public ResponseEntity<Void> transfer(@RequestBody TransferDTO transferDTO) {
        operationService.transfer(transferDTO.getAccountIdSource(), transferDTO.getAccountIdDestination(), transferDTO.getAmount());
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/bankAccount/{id}/operationsHistory")
    public ResponseEntity<AccountHistoryDTO> getAllOperation(@PathVariable String id
            ,@RequestParam(name = "page", defaultValue = "0") int page
            ,@RequestParam(name = "size", defaultValue = "5") int size) {
        return new ResponseEntity<>(operationService.getAccountHistory(id, page, size), HttpStatus.OK);
    }
}
