package cleaningmanager.rest;

import cleaningmanager.domain.Employee;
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
@RequestMapping("/api/employees")
public class EmployeeController {
    
    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    
    @GetMapping(path = "/one")
    public Employee getEmployee() {
        return employeeService.getEmployeeById(1L);
    }
    
    @GetMapping(path = "/all")
    public List<Employee> getListOfAllEmployee() {
        return employeeService.getListOfAllEmployee();
    }
    
}
