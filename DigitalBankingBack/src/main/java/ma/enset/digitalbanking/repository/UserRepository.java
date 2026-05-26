package ma.enset.digitalbanking.repository;

import ma.enset.digitalbanking.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {
    User findByName(String name);
}
