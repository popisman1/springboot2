package cleaningmanager.domain;

import java.time.LocalDate;
import java.util.UUID;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author awi
 */
public class EmployeeTest {
    
    public EmployeeTest() {
    }
   
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

   
    /**
     * Test of generateUuid method, of class Employee.
     */
    @Test
    public void generatedUuidShouldMatchRegEx() {
        System.out.println("GeneratedUuidShouldMatchRegEx");
        Employee instance = new Employee();
        instance.generateUuid();
        assertTrue(instance.getUuid().toString()
                .matches("^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[1-5][0-9a-fA-F]{3}-[89abAB][0-9a-fA-F]{3}-[0-9a-fA-F]{12}$"));
    }
    
}
