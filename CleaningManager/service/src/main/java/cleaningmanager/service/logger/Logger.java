package cleaningmanager.service.logger;

import java.util.function.Supplier;

/**
 *
 * @author awi
 */
public interface Logger {

    void info(Supplier<String> messageSupplier);
    void error(Throwable e);
    
    static Logger get() {
        //return new BasicLogger();
        return new JavaApiLogger();
    }
    
}
