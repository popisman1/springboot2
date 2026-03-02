package cleaningmanager.service.logger;

/**
 *
 * @author awi
 */
public interface Logger {
    void info(String message);
    void error(Exception e);
    
    static Logger get() {
        return new BasicLogger();
    }
    
}
