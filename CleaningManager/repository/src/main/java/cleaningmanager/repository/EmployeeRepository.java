package cleaningmanager.repository;

import cleaningmanager.domain.Employee;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author awi
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>{
     
    public Optional<Employee> findByUuid(String uuid);
    
}
