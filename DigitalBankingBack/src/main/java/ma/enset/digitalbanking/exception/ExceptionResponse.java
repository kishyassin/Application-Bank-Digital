package ma.enset.digitalbanking.exception;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ExceptionResponse {
    private LocalDateTime timestamp;
    private int status;
    private String error;    // Label du status (ex: "Bad Request")
    private String message;  // Votre message personnalisé
    private String path;
}
