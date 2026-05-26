package ma.enset.digitalbanking.repository;

import ma.enset.digitalbanking.model.Customer;
import ma.enset.digitalbanking.model.enumeration.CustomerStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, String> {
    List<Customer> findCustomersByCustomerStatus(CustomerStatus customerStatus);

    List<Customer> findCustomersByName(String name);

    @Query("select c from Customer c where c.name like %:kw% or c.email like %:kw%")
    List<Customer> searchCustomerByKeyword(@Param("kw") String kw);
}
