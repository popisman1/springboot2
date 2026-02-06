package cleaningmanager.repository;

import java.util.List;
import org.springframework.stereotype.Repository;

/**
 *
 * @author awi
 */
@Repository
public class EmployeeRepository {

     public record Employee(String name, int birthYear){}
     
     public Employee get() {
        return new Employee("Kalle Karlsson", 2001);
    }
    
    public List<Employee> getAll() {
        return List.of(new Employee("Kalle Karlsson", 2001), new Employee("Albert Einstein", 1879));
    }
}
