package cleaningmanager.rest;

import cleaningmanager.repository.EmployeeRepository;
import cleaningmanager.service.EmployeeService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author awi
 */
@RestController
@RequestMapping("/api")
public class EmployeeController {
    
    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    
    @GetMapping(path = "/employees/one")
    public EmployeeRepository.Employee getEmployee() {
        return employeeService.getEmployee();
    }
    
    @GetMapping(path = "/employees/all")
    public List<EmployeeRepository.Employee> getListOfEmployee() {
        return employeeService.getListOfEmployee();
    }
    
}
