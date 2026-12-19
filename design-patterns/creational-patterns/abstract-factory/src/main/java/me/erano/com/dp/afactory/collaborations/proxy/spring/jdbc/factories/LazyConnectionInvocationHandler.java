package me.erano.com.dp.afactory.collaborations.proxy.spring.jdbc.factories;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.function.Supplier;

// Virtual Proxy (factory) -> LazyConnectionDataSourceProxy.LazyConnectionInvocationHandler
// Asıl factory, ondan ilk product istenene kadar yaratılmaz.
// Product'lar sarılmaz: istendikleri anda bağlantı zaten açılmıştır.
public class LazyConnectionInvocationHandler implements InvocationHandler {

    private final Supplier<Connection> targetSupplier;
    private Connection target;
    private boolean closed;

    public LazyConnectionInvocationHandler(Supplier<Connection> targetSupplier) {
        this.targetSupplier = targetSupplier;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        // Bu metotlar için bağlantı açmaya gerek yok.
        switch (method.getName()) {
            case "equals":
                return proxy == args[0];
            case "hashCode":
                return System.identityHashCode(proxy);
            case "toString":
                return "Lazy Connection proxy";
            case "close":
                closed = true;
                if (target != null) {
                    target.close();
                }
                return null;
            default:
                break;
        }

        if (closed) {
            throw new IllegalStateException("Connection is closed");
        }
        if (target == null) {
            target = targetSupplier.get();
        }
        try {
            return method.invoke(target, args);
        } catch (InvocationTargetException e) {
            throw e.getTargetException();
        }
    }
}
