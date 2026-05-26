package ma.enset.digitalbanking.conf;

import ma.enset.digitalbanking.exception.BankAccountNotFoundException;
import ma.enset.digitalbanking.exception.CustomerNotFoundException;
import ma.enset.digitalbanking.exception.InsufficientBalanceException;
import ma.enset.digitalbanking.exception.OperationNotFoundException;
import ma.enset.digitalbanking.exception.ExceptionResponse;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({
        CustomerNotFoundException.class, 
        BankAccountNotFoundException.class, 
        OperationNotFoundException.class, 
        InsufficientBalanceException.class, 
        UsernameNotFoundException.class
    })
    public ExceptionResponse handleClientNotFoundExc(Exception exception) {
        ExceptionResponse exceptionResponse = new ExceptionResponse();
        exceptionResponse.setError(exception.getLocalizedMessage());
        exceptionResponse.setMessage(exception.getMessage());
        exceptionResponse.setStatus(404);
        exceptionResponse.setTimestamp(LocalDateTime.now());
        return exceptionResponse;
    }
}
