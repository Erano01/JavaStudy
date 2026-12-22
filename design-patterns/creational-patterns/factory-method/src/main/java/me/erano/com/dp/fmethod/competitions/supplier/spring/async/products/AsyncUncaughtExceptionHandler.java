package me.erano.com.dp.fmethod.competitions.supplier.spring.async.products;

// Product -> org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler
public interface AsyncUncaughtExceptionHandler {

    void handleUncaughtException(Throwable ex, String methodName);
}
