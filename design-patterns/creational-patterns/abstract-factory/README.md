# What Does Abstract Factory Solve?
Creational patternlerden biri olan Abstract Factory. Birbirleri ile ilişkili veya birbirine bağımlı nesneler ailelerini yaratırken somut sınıflarını belirtmeden arayüz sağlar.
Ne zaman uygulanır: birden fazla product ailesi + aynı aileden productlar birlikte

Bu pattern ayrıca şu şekilde de bilinir : Kit

# Implementations
Abstract Factory Java dilinin özellikleri kullanarak ve diğer patternlar ile işbirliği yaptığında birçok farklı şekilde implement edilebilir. Yüzden fazla şekilde oluşturulabilir diyebiliriz.
Ancak kabaca kaç farklı abstract factory oluşturulabileceği 3 ana kategoride ve 9 alt kategoride incelenebilir.

## 1-) Inheritance-based (a class creates the product)
### Compile-time
- 1.1 Classic (Factory Method) — GoF Impl. 1
- 1.2 Parameterized make(kind) — GoF Impl. 3
  (not: içi switch + new ise burada; Map tutuyorsa 2 ya da 3'e kayar)
- 1.3 Enum
### Runtime
- 1.4 Reflection
- 1.5 ServiceLoader / SPI (+ statik newInstance() lookup)
- 1.6 DI container

## 2-) Prototype-based (an existing object is cloned)
- 2.1 Prototype as field — GoF Impl. 2
- 2.2 Prototype registry

## 3-) Function-reference-based (a stored function is called)
- 3.1 Supplier / lambda map

# Orthogonal Concerns
Ürünün nasıl yaratıldığını değiştirmez, yukarıdaki 3 kategorinin her biriyle birleştirilebilir.

### Factory Selection
- Config, statik newInstance()
- ServiceLoader / SPI
- DI container

### Factory Instance Management
- Tek örnek: singleton — GoF Impl. 1
- Aile başına bir örnek: multiton / enum
- Çok örnek: factory state taşıyorsa (örn. JDBC Connection)
- Scope başına örnek: ThreadLocal, DI scope
- Lazy / eager, thread-safety

### Family Safety
- Compile-time: generics (aileler karışmaz), enum / sealed interface (aile kümesi sabittir)
- Runtime: enum family tag, provider kontrolü (örn. ProviderMismatchException)

### Product Management
- Lifecycle: yeni / cache / pool
- Kapatma sorumluluğu: client (AutoCloseable) veya container
- Desteklenmeyen ürün: exception (örn. SQLFeatureNotSupportedException), Optional, Null Object

### API Evolution & Encapsulation
- Yeni ürün tipi eklemek: default metot, abstract class
- Somut sınıfları gizlemek: package-private, JPMS