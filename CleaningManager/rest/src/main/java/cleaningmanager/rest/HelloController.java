package cleaningmanager.rest;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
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

    @GetMapping(path = "/say")
    public String sayHello() {
        return "Hello, world!";
    }

    @GetMapping(path = "/say/{name}")
    public String sayHelloToCaller(@PathVariable(name = "name") String name) {
        return "Hello, " + name + "!";
    }

    @GetMapping(path = "/say/greeting")
    public Map<String, String> sayHelloToCallerWithMap() {
        return Map.of("message", "Hello, stranger!");
    }

    @GetMapping(path = "/say/greetingmessage")
    public Message sayHelloToCallerWithMessage() {
        return new Message("Hello, stranger in message!");
    }

    public record Message(String message) {

    }
}
