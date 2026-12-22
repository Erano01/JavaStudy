package me.erano.com.dp.fmethod.collaborations.supplier.commonslang.concurrent.creators;

// org.apache.commons.lang3.concurrent.ConcurrentInitializer
// Sadeleştirme: gerçekte FailableSupplier'ı extend eder ve get() checked ConcurrentException fırlatır.
public interface ConcurrentInitializer<T> {

    T get();
}
