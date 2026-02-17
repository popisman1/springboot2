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
    
    public Employee saveNewEmployee(Employee newEmployee) {
        newEmployee.generateUuid();
        return employeeRepository.save(newEmployee);
    }
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id).get();
    }
    
    public List<Employee> getListOfAllEmployee() {
        return employeeRepository.findAll();
    }
}
