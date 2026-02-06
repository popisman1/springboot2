package cleaningmanager.service;

import cleaningmanager.repository.EmployeeRepository;
import cleaningmanager.repository.EmployeeRepository.Employee;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author awi
 */
@Service
public class EmployeeService {
    
    private final EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    
    public Employee getEmployee() {
        return employeeRepository.get();
    }
    
    public List<Employee> getListOfEmployee() {
        return employeeRepository.getAll();
    }
}
