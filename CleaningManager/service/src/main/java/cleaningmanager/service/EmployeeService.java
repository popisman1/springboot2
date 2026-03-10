package cleaningmanager.service;

import cleaningmanager.domain.Employee;
import cleaningmanager.domain.Role;
import cleaningmanager.repository.EmployeeRepository;
import cleaningmanager.service.logger.Logger;
import java.util.List;
import java.util.function.Supplier;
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

    public Employee findEmployeeByUuid(String uuid) {
//        Logger.get().info(()->getBasicInfo());
//        Logger.get().info(this::getBasicInfo);
        Logger.get().info(()->"Called EmployeeService.findEmployeeByUuid");
//        Logger.get().info(new Supplier() {
//            @Override
//            public Object get() {
//                return "Called EmployeeService.findEmployeeByUuid";
//            }
//        });
        return employeeRepository.findByUuid(uuid).get();
    }

    public Employee saveNewEmployee(Employee newEmployee, String userUuid) {
        if (isAdmin(userUuid)) {
            newEmployee.createUuid();
            return employeeRepository.save(newEmployee);
        } else {
            throw new SecurityException("Access denied for operation, no admin rights");
        }
    }

    public Employee findEmployeeById(Long id) {
        return employeeRepository.findById(id).get();
    }

    public List<Employee> getListOfAllEmployee() {
        return employeeRepository.findAll();
    }

    boolean isAdmin(String userUuid) {
        return findEmployeeByUuid(userUuid).getRole() == Role.ADMIN;
    }
    
    // Dummy method to show method referensing in findEmployeeByUuid logging
    private String getBasicInfo() {
        return "BLA BLA BLA";
    }
}
