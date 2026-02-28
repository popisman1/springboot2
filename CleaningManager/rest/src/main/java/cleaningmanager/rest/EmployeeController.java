package cleaningmanager.rest;

import cleaningmanager.domain.Employee;
import cleaningmanager.service.EmployeeService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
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
    
    @GetMapping(path = "/byuuid/{uuid}")
    public Employee findEmployeeByUuid(@PathVariable(name = "uuid") String uuid) {
        return employeeService.findEmployeeByUuid(uuid);
    }
    
    
    
    @PostMapping(path = "")
    public Employee saveNewEmployee(@RequestBody Employee newEmployee, 
            @RequestHeader(name = "user-uuid") String userUuid) {
        return employeeService.saveNewEmployee(newEmployee, userUuid);
    }
    
    @GetMapping(path = "/{employeeId}")
    public Employee findEmployeeById(@PathVariable(name = "employeeId") Long id) {
        return employeeService.findEmployeeById(id);
    }
    
    @GetMapping(path = "")
    public List<Employee> getListOfAllEmployee() {
        return employeeService.getListOfAllEmployee();
    }
    
}
