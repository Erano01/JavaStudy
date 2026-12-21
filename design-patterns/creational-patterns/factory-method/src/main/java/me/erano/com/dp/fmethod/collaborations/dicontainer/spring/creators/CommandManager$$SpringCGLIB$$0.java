package me.erano.com.dp.fmethod.collaborations.dicontainer.spring.creators;

import me.erano.com.dp.fmethod.collaborations.dicontainer.spring.container.BeanFactory;
import me.erano.com.dp.fmethod.collaborations.dicontainer.spring.products.Command;

// ConcreteCreator -> gerçekte kaynak kodu yoktur, Spring bu sınıfı çalışma anında CGLIB ile üretir.
// Görünür olsun diye elle yazıldı. Yaptığı iş CglibSubclassingInstantiationStrategy'deki
// LookupOverrideMethodInterceptor ile aynıdır: dönüş tipine uyan bean'i container'dan ister.
//
// Diğer ConcreteCreator'lardan farkı: product'ı new ile kendisi yaratmaz.
//
// İsim: CommandManager$$SpringCGLIB$$0 -> Spring 6'nın üretilen sınıflara verdiği adın taklidi.
//   CommandManager -> üst sınıf, $$ -> ayraç ($ geçerli bir isim karakteridir, geleneksel olarak
//   üretilmiş kodda kullanılır), SpringCGLIB -> üreten araç, 0 -> sıra numarası ($$1, $$2 ...).
//   Spring 5'te sonda hash olurdu: CommandManager$$EnhancerBySpringCGLIB$$a1b2c3d4
//
public class CommandManager$$SpringCGLIB$$0 extends CommandManager {

    private final BeanFactory owner;

    public CommandManager$$SpringCGLIB$$0(BeanFactory owner) {
        this.owner = owner;
    }

    @Override
    protected Command createCommand() {
        return owner.getBean(Command.class);
    }
}

// CGLIB (Code Generation Library) -> çalışma anında sınıf üreten kütüphane.
//   .java yazılmaz, javac çalışmaz: alt sınıfın bytecode'u bellekte byte[] olarak üretilir (altta ASM),
//   JVM'e yüklenir ve Spring CommandManager yerine bu sınıfın nesnesini container'a koyar.
//   Override edilen metotlar çağrıyı bir callback'e (MethodInterceptor) yönlendirir; getBean() oradadır.
//   Kısıt: extends ettiği için final sınıfta, final/private metotta çalışmaz.
//   Spring kendi kopyasını spring-core içinde taşır (org.springframework.cglib), ayrıca eklenmez.
//   Orijinal proje artık geliştirilmiyor; Spring dışında yerine genelde Byte Buddy kullanılır.
//   Üretilen .class'ı diske yazdırmak için: -Dcglib.debugLocation=/tmp/cglib
//
// Alternatif: JDK Dynamic Proxy (java.lang.reflect.Proxy) -> JDK'nın içinde gelir.
//   extends etmez, interface implement eder; üretilen sınıfın adı $Proxy12 gibidir.
//   Çağrılar bir InvocationHandler'a gider. Yalnızca interface'teki metotlara karışabilir.
//
//                     JDK Dynamic Proxy           CGLIB
//   yöntem            interface'i implement eder  sınıftan extends eder
//   interface şart mı evet                        hayır
//   kısıtı            interface dışına karışamaz  final sınıf/metot olmaz
//   kaynağı           JDK                         harici (Spring'de gömülü)
//
// Burada neden CGLIB: CommandManager interface değil abstract sınıf. createCommand()'ı doldurmak için
//   alt sınıf gerekir, JDK Dynamic Proxy bunu yapamaz.