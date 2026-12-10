# Template Method Design Pattern

### Intent

Bir algoritmanın ana yapısını, bazı adımlarını alt sınıflara bırakarak bir fonksiyonda tanımla. Template Method, bir algoritmanın yapısını değiştirmeden, bazı adımlarının alt sınıflarda tekrar tanımlanmasına imkan sağlar.

### Motivation

Application ve Document sınıflarını sağlayan bir uygulama framework'ü düşünün. Application sınıfı, dosya gibi harici bir formatta saklanan mevcut dokümanları açmaktan sorumludur. Bir Document nesnesi, dokümandaki bilgiyi dosyadan okunduktan sonra temsil eder.

Framework ile oluşturulan uygulamalar, kendi ihtiyaçlarına göre Application ve Document sınıflarından alt sınıf türetebilir. Örneğin bir çizim uygulaması DrawApplication ve DrawDocument alt sınıflarını tanımlar. Bir hesap tablosu uygulaması ise SpreadsheetApplication ve SpreadsheetDocument alt sınıflarını tanımlar.

![Application ve Document sınıfları](src/main/resources/img.png)

Soyut Application sınıfı, bir dokümanı açma ve okuma algoritmasını OpenDocument operasyonunda tanımlar:

![OpenDocument](src/main/resources/img_2.png)

OpenDocument, bir dokümanı açmanın her adımını tanımlar. Dokümanın açılıp açılamayacağını kontrol eder, uygulamaya özgü Document nesnesini oluşturur, onu kendi doküman kümesine ekler ve Document'i bir dosyadan okur.

OpenDocument'e template method diyoruz. Bir template method, bir algoritmayı, alt sınıfların somut davranış sağlamak için override ettiği soyut operasyonlar cinsinden tanımlar. Application alt sınıfları, algoritmanın iki adımını tanımlar: dokümanın açılıp açılamayacağını kontrol eden adımı (CanOpenDocument) ve Document'i oluşturan adımı (DoCreateDocument). Document sınıfları, dokümanı okuyan adımı (DoRead) tanımlar. Template method ayrıca Application alt sınıflarına, ilgilenmeleri durumunda, dokümanın açılmak üzere olduğunu bildiren bir operasyon da tanımlar (AboutToOpenDocument).

Template method, algoritmanın bazı adımlarını soyut operasyonlarla tanımlayarak bu adımların sırasını sabitler, ancak Application ve Document alt sınıflarının bu adımları kendi ihtiyaçlarına göre değiştirmesine izin verir.

### Applicability

Template Method pattern'i şu durumlarda kullanılmalıdır:

- Bir algoritmanın değişmeyen kısımlarını bir kez implement etmek ve değişebilen davranışı implement etmeyi alt sınıflara bırakmak için.
- Alt sınıflar arasındaki ortak davranış, kod tekrarını önlemek için ortak bir sınıfa çıkarılıp orada toplanmalı olduğunda. Bu, Opdyke ve Johnson'ın [OJ93] tarif ettiği "genelleştirmek için refactoring"in iyi bir örneğidir. Önce mevcut koddaki farklılıkları belirlersiniz ve ardından bu farklılıkları yeni operasyonlara ayırırsınız. Son olarak, farklılık gösteren kodu bu yeni operasyonlardan birini çağıran bir template method ile değiştirirsiniz.
- Alt sınıf genişletmelerini kontrol etmek için. Belirli noktalarda "hook" operasyonlarını (bkz. Consequences) çağıran bir template method tanımlayabilirsiniz. Böylece genişletmelere yalnızca o noktalarda izin vermiş olursunuz.

### Structure

![Template Method yapısı](src/main/resources/img_1.png)

### Participants

- **AbstractClass** (Application)
  - Somut alt sınıfların bir algoritmanın adımlarını implement etmek için tanımladığı soyut primitive operasyonları tanımlar.
  - Bir algoritmanın iskeletini tanımlayan bir template method implement eder. Template method, primitive operasyonların yanı sıra AbstractClass'ta tanımlanan operasyonları veya diğer nesnelerin operasyonlarını da çağırır.
- **ConcreteClass** (MyApplication)
  - Algoritmanın alt sınıfa özgü adımlarını yerine getirmek için primitive operasyonları implement eder.

### Collaborations

- ConcreteClass, algoritmanın değişmeyen adımlarını implement etmek için AbstractClass'a güvenir.

### Consequences

Template method'lar, kodun yeniden kullanımı için temel bir tekniktir. Sınıf kütüphanelerinde özellikle önemlidirler, çünkü kütüphane sınıflarındaki ortak davranışı dışarı çıkarmanın yoludurlar.

Template method'lar, bazen "Hollywood prensibi" olarak adlandırılan ters çevrilmiş bir kontrol yapısına yol açar: "Bizi aramayın, biz sizi ararız" [Swe85]. Bu, bir üst sınıfın bir alt sınıfın operasyonlarını çağırmasını ifade eder; tersini değil.

Template method'lar şu tür operasyonları çağırır:

- somut operasyonlar (ConcreteClass'ta veya client sınıflarında);
- somut AbstractClass operasyonları (yani alt sınıflar için genel olarak faydalı olan operasyonlar);
- primitive operasyonlar (yani soyut operasyonlar);
- factory method'lar (bkz. Factory Method (107)); ve
- hook operasyonları: alt sınıfların gerekirse genişletebileceği varsayılan davranışı sağlar. Bir hook operasyonu varsayılan olarak çoğu zaman hiçbir şey yapmaz.

Template method'ların hangi operasyonların hook olduğunu (override edilebilir) ve hangilerinin soyut operasyon olduğunu (override edilmek zorunda) belirtmesi önemlidir. Soyut bir sınıfı etkili bir şekilde yeniden kullanmak için alt sınıf yazarları, hangi operasyonların override edilmek üzere tasarlandığını anlamalıdır.

Bir alt sınıf, bir üst sınıf operasyonunun davranışını, o operasyonu override edip üst sınıf operasyonunu açıkça çağırarak genişletebilir:

![DerivedClass::Operation](src/main/resources/img_3.png)

Ne yazık ki miras alınan operasyonu çağırmayı unutmak kolaydır. Böyle bir operasyonu bir template method'a dönüştürerek, alt sınıfların onu nasıl genişleteceğinin kontrolünü üst sınıfa verebiliriz. Fikir, üst sınıftaki bir template method'dan bir hook operasyonu çağırmaktır. Böylece alt sınıflar bu hook operasyonunu override edebilir:

![ParentClass::Operation](src/main/resources/img_4.png)

HookOperation, ParentClass'ta hiçbir şey yapmaz:

![ParentClass::HookOperation](src/main/resources/img_5.png)

Alt sınıflar, davranışı genişletmek için HookOperation'ı override eder:

![DerivedClass::HookOperation](src/main/resources/img_6.png)

### Related Patterns

Factory Method'lar (107) çoğu zaman template method'lar tarafından çağrılır. Motivation örneğinde DoCreateDocument factory method'u, OpenDocument template method'u tarafından çağrılır.

Strategy (315): Template method'lar, bir algoritmanın bir kısmını değiştirmek için kalıtımı kullanır. Strategy'ler ise algoritmanın tamamını değiştirmek için delegasyonu kullanır.
