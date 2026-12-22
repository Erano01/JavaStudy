# What Does Builder Pattern Solve?

# Implementations

Builder tarafının yapısını (UML) değiştiren yollar:
- 1.1 Classic (GoF) — Director + Builder arayüzü + ConcreteBuilder'lar
- 1.2 Static Nested Builder (Effective Java) — Director ve Builder arayüzü yok, builder product'ın içinde
- 1.3 Hierarchical Builder (Effective Java) — product hiyerarşisine paralel builder hiyerarşisi, `Builder<T extends Builder<T>>`
- 1.4 Step (Staged) Builder — her adım ayrı bir arayüz, zorunlu alanlar compile-time'da denetlenir

Dikkat:

-----------------------------------------------

## Orthogonal Concerns

### Builder Interface Design
##### Fluent (method chaining) / void metotlar
##### Lambda ile yapılandırma (`Consumer<Builder>`)

### Validation Time
- Setter içinde
- build() içinde
- Product constructor'ında

### Product Mutability
- Immutable
- Mutable

### Builder Reuse
- Tek kullanımlık
- Tekrar kullanılabilir

### Builder Creation
- Elle yazılan
- Kod üretimi (Lombok @Builder, AutoValue, Immutables)

-----------------------------------------------

## Collaboration With Other Patterns/Mechanisms
### 1-) Composite Pattern
### 2-) Abstract Factory
### 3-) Static Factory Method
### 4-) Prototype Pattern
### 5-) Strategy Pattern

-----------------------------------------------

## Competition With Other Patterns/Mechanisms
Aynı soruna farklı çözümlerdir: Builder yerine ne zaman seçilirler?

### 1-) Constructor / Telescoping Constructor
### 2-) JavaBeans (setter'lar)
### 3-) Static Factory Method
### 4-) Abstract Factory
### 5-) Factory Method
### 6-) Prototype Pattern

Builder'ın kazandığı yer:
