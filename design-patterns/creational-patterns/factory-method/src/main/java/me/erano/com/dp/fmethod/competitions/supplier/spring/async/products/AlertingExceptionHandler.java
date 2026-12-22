package me.erano.com.dp.fmethod.competitions.supplier.spring.async.products;

// ConcreteProduct -> Spring'de yoktur, uygulamanın yazdığı handler'ı temsil eder
public class AlertingExceptionHandler implements AsyncUncaughtExceptionHandler {

    public AlertingExceptionHandler() {
        System.out.println("  creating AlertingExceptionHandler");
    }

    @Override
    public void handleUncaughtException(Throwable ex, String methodName) {
        System.out.println("  alert: " + methodName + " -> " + ex.getMessage());
    }
}
