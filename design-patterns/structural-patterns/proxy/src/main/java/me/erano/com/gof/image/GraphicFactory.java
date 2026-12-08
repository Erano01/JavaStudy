package me.erano.com.gof.image;

import me.erano.com.gof.image.proxies.DynamicImageProxy;
import me.erano.com.gof.image.proxies.ProtectionImageProxy;
import me.erano.com.gof.image.proxies.VirtualSmartImageProxy;

import java.lang.reflect.Proxy;

public class GraphicFactory {

    public static Graphic getImageFromVirtualSmartImageProxy(String name) {
        return new VirtualSmartImageProxy(name);
    }

    public static Graphic getImageFromDynamicProxy(String name) {
        return (Graphic) Proxy.newProxyInstance(
                GraphicFactory.class.getClassLoader(),
                new Class[] { Graphic.class },
                new DynamicImageProxy(name)
        );
    }

    public static Graphic getImageFromProtectionImageProxy(String name, boolean accessGranted){
        return new ProtectionImageProxy(name, accessGranted);
    }


}
