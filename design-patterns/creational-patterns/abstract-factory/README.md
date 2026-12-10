# What Does Abstract Factory Solve?

## GoF & Java Implementation Ways:
Abstract Factory Java dilinin özellikleri veya diğer patternlar ile işbirliği yaptığında birçok farklı şekilde implement edilebilir.


### 1-) Factory Method (GoF Implementation 1): 
Her product için bir create metodu ve bu her create methodu aslında bir factory methoddur. UML'deki hali budur. Her aile için AbstractFactory'nin bir subclass'ı yazılır. GoF da bunu söylüyor: concrete factory, ürünleri genelde factory method'larla yaratır.
- Java örnekleri: java.sql.Connection, jakarta.jms.Session.

### 2-) Prototype Pattern Collaboration (GoF Implementation 2): 

### 3-) Singleton Pattern Collaboration (Enum & Singleton Factory)



------

2. Prototype tabanlı factory . Her aile için subclass yazılmaz. Tek bir concrete factory sınıfı, ailenin prototip nesneleriyle doldurulur ve create çağrıları bu prototipleri clone() ile kopyalar. Yeni bir aile eklemek yeni bir sınıf değil, yeni bir konfigürasyon demektir.
   WidgetFactory motif = new PrototypeWidgetFactory(new MotifWindow(), new MotifScrollBar());

3. Genişletilebilir (parametreli) factory (GoF Implementation 3). Her ürün için ayrı metot yerine tek bir make(kind) metodu olur. Java'da generic ve Class token'ı kullanıldığında tip güvenli hale gelir:
   <T> T create(Class<T> productType);
- Esnektir: yeni bir ürün tipi eklemek arayüzü değiştirmez. Bedeli şu: hangi ürünlerin desteklendiğini derleyici kontrol edemez, hata runtime'da çıkar.
- BeanFactory.getBean(Class) ve Guice'ın Injector.getInstance(Class) metodu bu şekle benzer. Ancak bunlarda ürün ailesi kavramı yok, bu yüzden tam bir abstract factory sayılmazlar.

4. Singleton factory (GoF Implementation 1). Her aile için concrete factory'den tek bir örnek bulunur.

5. Enum ile factory. Her enum sabiti bir concrete factory olur. Enum singleton'da olduğu gibi tekillik, serileştirme güvenliği ve ailelerin listesi (values()) kendiliğinden gelir:
enum Theme implements WidgetFactory {
    MOTIF { public Window createWindow() { return new MotifWindow(); } ... },
    PM    { public Window createWindow() { return new PMWindow(); } ... };
}

6. Lambda / Supplier ile kompozisyon. Subclass yerine fonksiyonlar kullanılır ve factory'nin kendisi bir veri nesnesi olur:
record WidgetFactory(Supplier<Window> window, Supplier<ScrollBar> scrollBar) {}
WidgetFactory motif = new WidgetFactory(MotifWindow::new, MotifScrollBar::new);
Sınıf patlamasını önler. Fakat ailenin tutarlılığını (Motif ürünlerinin birlikte kullanılmasını) artık hiçbir sınıf garanti etmez, bu sorumluluk factory'yi kuran koda geçer.

7. Statik newInstance() ile sağlayıcı arama. Abstract factory sınıfının kendisi hangi concrete factory'nin kullanılacağını keşfeder. Sırasıyla system property'ye, META-INF/services kaydına ve son olarak varsayılan implementasyona bakar.
- Örnekler: DocumentBuilderFactory, TransformerFactory, XPathFactory, XMLInputFactory.

8. ServiceLoader / SPI. Concrete factory'ler classpath'teki jar'lardan gelir ve uygulama kodu onları hiç new ile yaratmaz.
- JDBC sürücüleri META-INF/services/java.sql.Driver üzerinden kaydolur.
- JDK'da güzel iki örnek daha var:
  - java.nio.file.FileSystem: Path, PathMatcher, WatchService ailesini üretir. ZipFileSystem'den alınan bir Path'i varsayılan dosya sisteminin bir operasyonuna verirsen ProviderMismatchException alırsın, yani aile kısıtı gerçekten uygulanıyor.
  - java.nio.channels.spi.SelectorProvider: Selector ve channel ailesini üretir. Başka bir sağlayıcının channel'ını bir Selector'a kaydetmek IllegalSelectorException fırlatır.

9. DI container ile seçim. Abstract factory bir arayüz bean'idir, hangi concrete factory'nin kullanılacağına container karar verir:
- Spring'de @Profile("prod"), @ConditionalOnClass / @ConditionalOnProperty gibi koşullar.
- Spring Boot'un JMS ve DataSource auto-configuration'ı tam olarak bunu yapıyor: classpath'te hangi sağlayıcı varsa o ailenin factory'si bean olarak gelir.

10. Generic'lerle derleme zamanında aile kontrolü. Ailenin karıştırılmasını derleyici yakalar:
interface WidgetFactory<W extends Window, S extends ScrollBar> { W createWindow(); S createScrollBar(); }
Bu yapı sealed interface'lerle birleştirilip daha da sıkılaştırılabilir. Bedeli imzaların karmaşıklaşması. Bu yüzden JDK'daki örnekler aile kontrolünü runtime'da yapmayı tercih ediyor (yukarıdaki NIO exception'ları gibi).

┌──────────────────────┬─────────────────────────────────────┬────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────┐
│       Varyant        │      İşbirliği yaptığı pattern      │                                                                                 Nasıl                                                                                  │
├──────────────────────┼─────────────────────────────────────┼────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────┤
│ Klasik (GoF UML)     │ Factory Method                      │ Her createX() metodu aslında bir factory method. GoF da bunu söylüyor: concrete factory, ürünleri genelde factory method'larla yaratır.                                │
├──────────────────────┼─────────────────────────────────────┼────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────┤
│ Prototype tabanlı    │ Prototype                           │ Concrete factory ürünleri new ile değil, elindeki prototipleri kopyalayarak üretiyor.                                                                                  │
├──────────────────────┼─────────────────────────────────────┼────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────┤
│ Singleton factory    │ Singleton                           │ Her aile için tek bir factory örneği oluyor (NpgsqlFactory.Instance gibi).                                                                                             │
├──────────────────────┼─────────────────────────────────────┼────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────┤
│ Enum                 │ Singleton                           │ Enum singleton tekniği; her sabit hem bir concrete factory hem de bir singleton.                                                                                       │
├──────────────────────┼─────────────────────────────────────┼────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────┤
│ Parametreli          │ Genelde Prototype veya bir registry │ İçeride Map<Class, Prototype> ya da Map<Class, Supplier> tutuluyor. GoF da parametreli factory'nin Prototype ile kolaylaştığını yazıyor.                               │
│ create(Class)        │                                     │                                                                                                                                                                        │
├──────────────────────┼─────────────────────────────────────┼────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────┤
│ newInstance() / SPI  │ Service Locator (GoF dışı) ve       │ Concrete factory'yi bulan kısım Service Locator. newInstance() ise Effective Java'daki statik factory metodu. Bu, GoF'taki Factory Method ile aynı şey değil: GoF'unki │
│                      │ statik factory metodu               │  subclass'ın override ettiği bir metot, statiği ise sadece new yerine kullanılan bir metot.                                                                            │
├──────────────────────┼─────────────────────────────────────┼────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────┤
│ DI container         │ Dependency Injection / IoC (GoF     │ Concrete factory'yi Client seçmiyor, container dışarıdan veriyor.                                                                                                      │
│                      │ dışı)                               │