package ma.enset.digitalbanking.mappers;

import lombok.RequiredArgsConstructor;
import ma.enset.digitalbanking.dto.BankAccountDTO;
import ma.enset.digitalbanking.dto.CurrentAccountDTO;
import ma.enset.digitalbanking.dto.CustomerAccountDTO;
import ma.enset.digitalbanking.dto.SavingAccountDTO;
import ma.enset.digitalbanking.model.BankAccount;
import ma.enset.digitalbanking.model.CurrentAccount;
import ma.enset.digitalbanking.model.SavingAccount;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class BankMapper {

    private final CustomerMapper customerMapper;


    public CurrentAccountDTO fromCurrentAccountToDTO(CurrentAccount currentAccount) {
        CurrentAccountDTO currentAccountDTO = new CurrentAccountDTO();
        BeanUtils.copyProperties(currentAccount, currentAccountDTO);
        currentAccountDTO.setCustomerDTO(customerMapper.fromCustomerToCustomerDTO(currentAccount.getCustomer()));
        currentAccountDTO.setType("Current Account");
        return currentAccountDTO;
    }

    public CurrentAccount fromCurrentAccountDTOtoCurrent(CurrentAccountDTO currentAccountDTO) {
        CurrentAccount currentAccount = new CurrentAccount();
        BeanUtils.copyProperties(currentAccountDTO, currentAccount);
        return currentAccount;
    }

    public SavingAccountDTO fromSavingAccountToDTO(SavingAccount savingAccount) {
        SavingAccountDTO savingAccountDTO = new SavingAccountDTO();
        BeanUtils.copyProperties(savingAccount, savingAccountDTO);
        savingAccountDTO.setCustomerDTO(customerMapper.fromCustomerToCustomerDTO(savingAccount.getCustomer()));
        savingAccountDTO.setType("Saving Account");
        return savingAccountDTO;
    }

    public SavingAccount fromSavingAccountDTOToSaving(SavingAccountDTO savingAccountDTO) {
        SavingAccount savingAccount = new SavingAccount();
        BeanUtils.copyProperties(savingAccountDTO, savingAccount);
        return savingAccount;
    }


    public CustomerAccountDTO accountsToCustomerAccountDTO(BankAccount bankAccount) {
        CustomerAccountDTO customerAccountDTO = new CustomerAccountDTO();
        BeanUtils.copyProperties(bankAccount, customerAccountDTO);
        if (bankAccount instanceof SavingAccount) {
            customerAccountDTO.setType("Saving Account");
        }else {
            customerAccountDTO.setType("Current Account");
        }
        return customerAccountDTO;
    }
}
