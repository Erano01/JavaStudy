# What Does Abstract Factory Solve?
Creational patternlerden biri olan Abstract Factory. Birbirleri ile ilişkili veya birbirine bağımlı nesneler ailelerini yaratırken somut sınıflarını belirtmeden arayüz sağlar.
Ne zaman uygulanır: birden fazla product ailesi + aynı aileden productlar birlikte

Bu pattern ayrıca şu şekilde de bilinir : Kit

# Implementations
Abstract Factory, Java dilinin özellikleri kullanılarak ve diğer patternlar ile işbirliği yaparak birçok farklı şekilde implement edilebilir.

Factory tarafının yapısını (UML) değiştiren yollar:
- 1.1 Classic — aile başına bir ConcreteFactory sınıfı (Factory Method kullanır)
- 1.2 Enum — aile başına bir enum sabiti

Dikkat: Enum ile yazılmış çok product'lı, tam bir Abstract Factory ekosistemde nadirdir. Çünkü Abstract Factory'nin asıl gücü yeni aile eklenebilmesidir, enum ise aile kümesini kapatır.

## Collaboration With Other Patterns/Mechanisms
### 1-) Prototype Pattern (an existing object is cloned)
Factory'ye product'ın instance'i verilir, factory onu kopyalar.
- Prototype as field -> her product için ayrı alan — GoF Impl. (örnek: prototype.gof.maze)
- Prototype registry (Map) -> prototype'lar anahtarla seçilir (örnek: prototype.jmonkeyengine)

Dikkat: kopyada neyin paylaşılacağına karar vermek gerekir (shallow / deep copy).

### 2-) Supplier<T> / Strategy Pattern
Factory'ye product'ın nasıl yaratılacağı verilir, factory onu çağırır.
- Supplier<T> -> a stored function is called - functional paradigm way
  - Supplier as field
  - Supplier registry (Map)
- Strategy Pattern -> kendi interface'in + sınıfları (WallCreator, BombedWallCreator)

### 3-) Builder Pattern
Product'ı yaratmak çok adım veya parametre gerektiriyorsa, factory onu içeride builder ile kurar ya da client'a ailesine uygun bir builder döner.

### 4-) Singleton Pattern
Genelde aile başına tek factory yeterli olduğu için, state tutmayan ConcreteFactory singleton yapılabilir.

### 5-) Decorator / Proxy Pattern
Factory, aynı arayüzü uygulayan başka bir factory ile sarılır; client değişmeden product'lara loglama, cache gibi davranışlar eklenir.

### 6-) Bridge Pattern
Factory, Bridge'in abstraction'ı ile ona uygun implementor'ı birlikte yaratır; client hangi implementor'ın seçildiğini bilmez.

## Orthogonal Concerns
Factory'nin mimarisini ve product'ın nasıl yaratıldığını değiştirmez, yukarıdakilerin her biriyle birleştirilebilir.

### Factory Interface Design
##### Parameterized make(kind)
Factory'nin dışarıya nasıl göründüğünü belirler, product'ın nasıl yaratıldığını değil. İçerisi yaratma şekline göre değişir:
- new -> switch + new
- Prototype -> switch / Map + object copy
- Supplier / Strategy -> switch / Map + supplier.get() / creator.create()

### Factory Selection
- Hard-coded -> new MotifWidgetFactory() (compile-time)
- Config + reflection -> Class.forName(...) (runtime)
- ServiceLoader / SPI -> internally uses reflection (runtime)
- DI container (genelde runtime)
