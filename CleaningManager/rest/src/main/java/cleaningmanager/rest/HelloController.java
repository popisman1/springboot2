package cleaningmanager.rest;

import cleaningmanager.repository.EmployeeRepository.Employee;
import cleaningmanager.service.EmployeeService;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


/**
 *
 * @author awi
 */
@RestController
@RequestMapping("/api")
public class HelloController {
    
    

    @GetMapping // Ingen extra väg => svarar på "/api"
    public String rootEndpoint() {
        return "This is the root endpoint of /api";
    }

    @GetMapping(path = "/hello")
    public String sayHello() {
        return "Hello, world!";
    }

    @GetMapping(path = "/hello/{name}")
    public String sayHelloToCaller(@PathVariable(name = "name") String name) {
        return "Hello, " + name + "!";
    }

    @GetMapping(path = "/hellobyparam")
    public String sayHelloWithRequestParam(
            @RequestParam(name = "firstName", required = false, defaultValue = "No Firstname") String firstName,
            @RequestParam(name = "lastName", required = false, defaultValue = "No Lastname") String lastName) {
        return "Hello " + firstName + " " + lastName + "!";
    }

    @GetMapping(path = "/hellobymap")
    public Map<String, String> sayHelloToCallerWithMap() {
        return Map.of("message", "Hello, stranger!");
    }

    @GetMapping(path = "/hellobymessage")
    public Message sayHelloToCallerWithMessage() {
        return new Message("Hello, stranger in message!");
    }

    public record Message(String message) {

    }
}
