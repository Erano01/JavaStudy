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
Creator'ın mimarisini değiştirmez, yukarıdakilerin her biriyle birleştirilebilir.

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

-----------------------------------------------

## Competition With Other Patterns/Mechanisms

