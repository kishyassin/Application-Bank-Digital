package ma.enset.digitalbanking.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data @AllArgsConstructor @NoArgsConstructor
@ToString
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "TYPE", length = 15)
public class User {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;
    private String password;
    private String role;
}
