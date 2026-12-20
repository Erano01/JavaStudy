# What Does Factory Method Solve?
Nesne yaratmak için bir arayüz tanımlayın, ama  hangi sınıfın instance'inin oluşturulacağını sub-classların karar vermesini sağlayın. 
Factory Method bir sınıfın örneğinin oluşturulmasını subclasslara ertelemesine izin verir.

Not: bir sınıf, kullanacağı product'ın somut tipini önceden bilemiyorsa bu pattern kullanılabilir.

Also known as: Virtual Constructor

Factory Method'da sınıf, ihtiyaç duyduğu nesnenin üretimini kendi alt sınıflarına bırakır (inheritance). Abstract Factory'de ise üretimi dışarıdan aldığı bir factory nesnesine devreder (composition).
Abstract Factory, factory method'u genelde kullanır, her zaman değil. GoF da "often implemented with factory methods" diyor ve alternatif olarak Prototype'ı gösteriyor.

# Implementations
Factory Method, Java dilinin özellikleri kullanılarak ve diğer patternlar ile işbirliği yaparak birçok farklı şekilde implement edilebilir.

Creator tarafının yapısını (UML) değiştiren yollar:
- 1.1 Classic — product varyantı başına bir ConcreteCreator sınıfı
  - abstract class -> ortak mantık ve state tutabilir, factory method protected olabilir (classic.gof.document)
  - concrete class -> varsayılan product'ı vardır, override isteğe bağlıdır (classic.gof.maze)
  - interface -> iş mantığı default method'larda, state tutamaz, factory method public olmak zorundadır (classic.javase.collections)
- 1.2 Enum — product varyantı başına bir enum sabiti

Dikkat: Enum, creator kümesini kapatır. Factory Method'un asıl gücü ise dışarıdan yeni alt sınıf eklenebilmesidir.

-----------------------------------------------

## Orthogonal Concerns
Creator'ın mimarisini değiştirmez, Classic / Enum yapılarıyla ve Collaboration başlığındakilerle birleştirilebilir. Competition başlığındakilerle birleşmez, çünkü onlar Factory Method'un yerine seçilir.

### Factory Method Design
##### Parameterized create(id)
Aynı product tipinin hangi varyantının üretileceği parametreyle seçilir. Alt sınıf override edip yeni id ekleyebilir, tanımadıklarını super.create(id)'ye bırakır. (classic.parameterized.gof)

### Product Creation Time
- Eager -> product, iş mantığı çalışırken hemen yaratılır
- Lazy initialization -> product ilk istendiğinde yaratılır ve saklanır (classic.gof.lazyinitialization)

Dikkat: factory method constructor'dan çağrılmamalıdır, alt sınıfın field'ları henüz atanmamış olur.

### Creator Selection
- Hard-coded -> new MyApplication() (compile-time)
- Config + reflection -> Class.forName(...) (runtime)
- ServiceLoader / SPI -> internally uses reflection (runtime)
- DI container (genelde runtime)

-----------------------------------------------

## Collaboration With Other Patterns/Mechanisms
Override edilen factory method yerinde durur, diğer pattern onun etrafında veya içinde çalışır.

### 1-) Template Method Pattern
Üst sınıf algoritmanın adımlarını sabitler, yaratma adımını factory method olarak alt sınıfa bırakır. En sık görülen birlikteliktir.

Örnek:
- libGDX BaseShaderProvider -> getShader() içinden createShader() çağrılır (collaborations.templatemethod.libgdx.shader)
- LWJGL CustomBuffer -> slice() içinden create() çağrılır (collaborations.templatemethod.lwjgl.buffer)

### 2-) `Supplier<T>` / Strategy Pattern
Alt sınıf, product'ın nasıl yaratılacağını dışarıdan verilen nesneye devreder. Böylece her product için yeni alt sınıf yazmak gerekmez.

Örnek: ThreadLocal.withInitial(supplier) -> arka plandaki alt sınıf initialValue()'yu override eder ve supplier.get() çağırır.

### 3-) Prototype Pattern
Factory method, product'ı new ile yaratmak yerine eldeki örneği kopyalar. Yaratmak pahalıysa işe yarar.

Örnek: libGDX ParticleEffectPool.newObject() -> efekt dosyası tekrar okunmaz.

### 4-) Object Pool
Havuz, saklama ve tekrar kullanma mantığını üstlenir. Boş nesne yoksa yenisini factory method ile alt sınıfa yarattırır.

Örnek: Apache Commons Pool BasePooledObjectFactory.create()

### 5-) DI Container
Factory method abstract bırakılır, container çalışma anında alt sınıf üretip onu override eder. ConcreteCreator'ı geliştirici değil framework yazar.

Örnek: Spring @Lookup -> singleton bean, her çağrıda yeni bir prototype bean alır. (collaborations.dicontainer.spring)

### 6-) Iterator Pattern
Koleksiyon, kendi iç yapısına uygun iterator'ı factory method ile yaratır. (classic.javase.collections)

-----------------------------------------------

## Competition With Other Patterns/Mechanisms
Aynı soruna farklı çözümlerdir: Factory Method yerine ne zaman seçilirler?

### 1-) Static Factory Method
Karar alt sınıfa bırakılmayacaksa ve metodun kendisi verebiliyorsa. Adı benzese de override edilemez, GoF pattern'i değildir.

Örnek: EnumSet.noneOf() -> sabit sayısına göre RegularEnumSet veya JumboEnumSet döner.

### 2-) `Supplier<T>` / Strategy Pattern
Alt sınıf yazmanın tek sebebi product'ı değiştirmekse. Sınıf, yaratma işini parametre olarak alır. (inheritance yerine composition)

Örnek: Stream.generate(supplier)

### 3-) Abstract Factory
Birden fazla product birlikte ve uyumlu kullanılmak zorundaysa.

### 4-) Prototype Pattern
Kaynak nesne zaten client'ın elindeyse ve onun kopyası gerekiyorsa.

### 5-) Builder Pattern
Sorun hangi tipin yaratılacağı değil, tek bir product'ın adım adım kurulmasıysa.

### 6-) DI Container
Product uygulama açılırken bir kez yaratılıp enjekte edilecekse. Sınıf product'ı yaratmaz, hazır alır. (competitions.dicontainer.spring)

Factory Method'un kazandığı yer: sınıfın kendi iş mantığı varsa, zaten extend edilecekse ve sadece yaratma adımı değişiyorsa.
