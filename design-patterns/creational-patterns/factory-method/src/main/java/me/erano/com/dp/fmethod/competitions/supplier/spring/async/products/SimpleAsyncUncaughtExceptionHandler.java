package me.erano.com.dp.fmethod.competitions.supplier.spring.async.products;

// ConcreteProduct (varsayılan) -> org.springframework.aop.interceptor.SimpleAsyncUncaughtExceptionHandler
public class SimpleAsyncUncaughtExceptionHandler implements AsyncUncaughtExceptionHandler {

    public SimpleAsyncUncaughtExceptionHandler() {
        System.out.println("  creating SimpleAsyncUncaughtExceptionHandler");
    }

    @Override
    public void handleUncaughtException(Throwable ex, String methodName) {
        System.out.println("  log: " + methodName + " -> " + ex.getMessage());
    }
}
