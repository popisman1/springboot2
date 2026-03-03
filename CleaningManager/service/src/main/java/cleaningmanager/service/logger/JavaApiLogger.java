package cleaningmanager.service.logger;

import java.util.function.Supplier;
import java.util.logging.Level;

/**
 *
 * @author awi
 */
class JavaApiLogger implements Logger {

    @Override
    public void info(Supplier<String> messageSupplier) {
        java.util.logging.Logger.getLogger(JavaApiLogger.class.getName()).log(Level.INFO,
                messageSupplier);
    }

    @Override
    public void error(Throwable e) {
        java.util.logging.Logger.getLogger(JavaApiLogger.class.getName()).log(Level.SEVERE, e.getMessage(), e);
    }

}
