package cleaningmanager.service.logger;

/**
 *
 * @author awi
 */
public class BasicLogger implements Logger {

    @Override
    public void info(String message) {
        System.out.println(message);
    }

    @Override
    public void error(Exception e) {
        e.printStackTrace(System.err);
    }
    
}
