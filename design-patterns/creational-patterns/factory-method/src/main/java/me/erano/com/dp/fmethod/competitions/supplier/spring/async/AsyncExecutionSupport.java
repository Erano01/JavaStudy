package me.erano.com.dp.fmethod.competitions.supplier.spring.async;

import java.util.function.Supplier;

import me.erano.com.dp.fmethod.competitions.supplier.spring.async.products.AsyncUncaughtExceptionHandler;
import me.erano.com.dp.fmethod.competitions.supplier.spring.async.products.SimpleAsyncUncaughtExceptionHandler;

// org.springframework.aop.interceptor.AsyncExecutionAspectSupport -> @Async metotlarını çalıştıran sınıf
// Handler'ı değiştirmek için bu sınıfı extend etmek gerekmez, supplier verilir.
// Factory Method ile yapılsaydı: protected AsyncUncaughtExceptionHandler createHandler()
//
// Aynı sınıfta Factory Method da vardır: varsayılan executor protected getDefaultExecutor() ile bulunur ve
// AsyncExecutionInterceptor onu override eder. Orada framework'ün kendi alt sınıfı karar verir,
// handler'da ise uygulama geliştiricisi. (Burada executor kısmı yoktur, iş aynı thread'de çalışır.)
public class AsyncExecutionSupport {

    private final SingletonSupplier<AsyncUncaughtExceptionHandler> exceptionHandler;

    // null verilebilir
    public AsyncExecutionSupport(Supplier<AsyncUncaughtExceptionHandler> exceptionHandler) {
        this.exceptionHandler = new SingletonSupplier<>(exceptionHandler, SimpleAsyncUncaughtExceptionHandler::new);
    }

    public void execute(String methodName, Runnable task) {
        try {
            task.run();
        } catch (RuntimeException e) {
            exceptionHandler.get().handleUncaughtException(e, methodName); // ilk hatada yaratılır
        }
    }
}
