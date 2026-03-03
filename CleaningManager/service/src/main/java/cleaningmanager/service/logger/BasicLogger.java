package cleaningmanager.service.logger;

import java.util.function.Supplier;

/**
 *
 * @author awi
 */
class BasicLogger implements Logger {

    @Override
    public void info(Supplier<String> messageSupplier) {
        System.out.println(messageSupplier.get());
    }

    @Override
    public void error(Throwable e) {
        e.printStackTrace(System.err);
    }
    
}
