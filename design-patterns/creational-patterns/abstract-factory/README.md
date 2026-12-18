# What Does Abstract Factory Solve?
Creational patternlerden biri olan Abstract Factory. Birbirleri ile ilişkili veya birbirine bağımlı nesneler ailelerini yaratırken somut sınıflarını belirtmeden arayüz sağlar.
Ne zaman uygulanır: birden fazla product ailesi + aynı aileden productlar birlikte

Bu pattern ayrıca şu şekilde de bilinir : Kit

# Implementations
Abstract Factory Java dilinin özellikleri kullanarak ve diğer patternlar ile işbirliği yaptığında birçok farklı şekilde implement edilebilir. Yüzden fazla şekilde oluşturulabilir diyebiliriz.

## 1-) Inheritance-based (a class creates the product)
- 1.1 Classic (Factory Method) — GoF Impl. uses Factory Method
- 1.2 Enum

## 2-) Prototype-based (an existing object is cloned)
- 2.1 Prototype as field — GoF Impl.
- 2.2 Prototype registry

## 3-) Function-reference-based (a stored function is called)
- 3.1 Supplier as field
- 3.2 Supplier registry (Map)

# Orthogonal Concerns
Ürünün nasıl yaratıldığını değiştirmez, yukarıdaki 3 kategorinin her biriyle birleştirilebilir.

### Factory Interface Design
#### Parameterized make(kind) -> 
GoF Impl. (GoF'ta prototype ve class tabanlı factory'lerle anılır). make(kind) factory'nin dışarıya nasıl göründüğünü belirler, ürünün nasıl yaratıldığını değil, ve implementasyon şekli değişir:
- Inheritance-based -> uses switch + new
- Prototype-based -> uses switch + object copy
- Function-reference-based ->uses switch / Map + supplier.get()

### Factory Selection
- Hard-coded -> new MotifWidgetFactory() (compile-time)
- Config + reflection -> Class.forName(...) (runtime)
- ServiceLoader / SPI -> internally uses reflection (runtime)
- DI container (genelde runtime)
