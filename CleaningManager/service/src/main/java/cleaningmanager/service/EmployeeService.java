package cleaningmanager.service;

import cleaningmanager.domain.Employee;
import cleaningmanager.repository.EmployeeRepository;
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
        return employeeRepository.findById(Long.MIN_VALUE).get();
    }
    
    public List<Employee> getListOfEmployee() {
        return employeeRepository.findAll();
    }
}
