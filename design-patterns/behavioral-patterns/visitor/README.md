# Visitor Design Pattern

// Bu design patternin ilk ismi “Walker” di sonrasında Visitor olarak değiştirildi.

### Intent

Bir nesne yapısının elementleri üzerinde çalışacak bir operasyon temsil et. Visitor, elementlerin sınıflarında değişiklik yapmadan onlar üzerinde çalışacak yeni bir operasyon tanımlamanıza izin verir.

// Kısaca Çözüm: Yeni bir operasyon ekleyerek var olan sınıfın kohezyonunu düşürmek yerine, her operasyon için yeni bir Visitor sınıfı yazmak. Visitor, gerektiği yerde kullanıldığında cohesion'u yükseltir.

// Ayrıca:
// Visitor uygulanmadığında: Nesne yapısındaki elementlere sürekli yeni operasyon eklenir ve bunlar element sınıflarının içine yazılır.
// - SRP'ye aykırıdır: Element sınıfı kendi sorumluluğunun yanında birbiriyle ilgisiz operasyonları da üstlenir. Değişmek için birden fazla sebebi olur ve kohezyonu düşer.
// - OCP'ye aykırıdır: Her yeni operasyon için var olan bütün element sınıflarını değiştirmek gerekir.

// Visitor uygulandığında:
// - SRP: Her operasyon kendi Visitor sınıfında toplanır, element sınıfları yalnızca kendi sorumluluğunu taşır.
// - OCP: Yeni operasyon, yeni bir Visitor sınıfı yazılarak eklenir. Element sınıfları değişmez.

// Dikkat: OCP yalnızca yeni operasyon eklerken sağlanır. Yeni bir element sınıfı eklenirse bütün Visitor'lar değişir. Bu yüzden Visitor, element sınıfları nadiren değişiyor ama sık sık yeni operasyon ekleniyorsa uygundur.

### Motivation

Programları soyut syntax ağacı (AST) olarak temsil eden bir derleyici düşünün.\
Bu ağaç üzerinde type-checking, kod üretimi, optimizasyon, akış analizi ve pretty-printing gibi birçok operasyon gerekir.\
Çoğu, düğümün türüne göre farklı davranır. Bu yüzden atama, değişken erişimi ve aritmetik ifade için ayrı düğüm sınıfları vardır.\
Belirli bir dil için bu sınıflar pek değişmez.

![Node hiyerarşisi](src/main/resources/node-hierarchy.png)

Operasyonları düğüm sınıflarına dağıtırsak:

- Type-checking kodu ile pretty-printing kodu aynı sınıfta karışır; anlamak ve bakım yapmak zorlaşır.
- Her yeni operasyon, genellikle tüm düğüm sınıflarının yeniden derlenmesini gerektirir.

Çözüm, ilgili operasyonları sınıflardan alıp visitor adlı ayrı bir nesnede toplamaktır. Ağaç dolaşılırken visitor elemanlara verilir. Onu kabul eden (accept) eleman, visitor'da kendi sınıfına karşılık gelen metodu çağırır ve kendisini argüman olarak geçer.

![Visitor olmadan ve Visitor ile](src/main/resources/visitor-vs-nonvisitor.png)

Tüm visitor'ların ortak üst sınıfı NodeVisitor'dır ve her düğüm sınıfı için bir operasyon bildirir.

![NodeVisitor hiyerarşisi](src/main/resources/node-visitor-hierarchy.png)

Böylece iki hiyerarşi oluşur: elemanlar (Node) ve operasyonlar (NodeVisitor).\
Yeni Node alt sınıfı gerekmedikçe, yeni fonksiyon eklemek için yeni bir NodeVisitor alt sınıfı yazmak yeterlidir.

### Applicability

Visitor'ı şu durumlarda kullanın:

- Nesne yapısı, arayüzleri farklı birçok sınıftan nesne içeriyorsa ve operasyonlar bunların somut sınıflarına bağlıysa.
- Birbiriyle ilgisiz birçok operasyon gerekiyorsa ve sınıfları bunlarla "kirletmek" istemiyorsanız. Nesne yapısını birden çok uygulama paylaşıyorsa, operasyonlar yalnızca ihtiyaç duyan uygulamada yer alır.
- Nesne yapısının sınıfları nadiren değişiyor, ama sık sık yeni operasyon ekleniyorsa. Sınıflar sık değişiyorsa operasyonları o sınıflarda tutmak muhtemelen daha iyidir, çünkü her değişiklik tüm visitor'ların arayüzünü etkiler.

### Structure

![Visitor yapısı](src/main/resources/visitor-structure.png)

### Participants

- Visitor (NodeVisitor)
  - Her ConcreteElement sınıfı için bir Visit operasyonu bildirir. Operasyonun adı ve imzası, isteği gönderen sınıfı belli eder; visitor da elemana kendi özel arayüzünden erişebilir.
- ConcreteVisitor (TypeCheckingVisitor)
  - Visitor'ın operasyonlarını gerçekleştirir; her biri algoritmanın ilgili sınıfa düşen parçasıdır.
  - Algoritmanın contextini sağlar ve yerel durumunu tutar. Bu durum çoğunlukla dolaşma sırasında sonuçları biriktirir.
- Element (Node)
  - Argüman olarak visitor alan bir Accept operasyonu tanımlar.
- ConcreteElement (AssignmentNode, VariableRefNode)
  - Accept operasyonunu gerçekleştirir.
- ObjectStructure (Program)
  - Elemanlarını sıralayabilir (enumerate).
  - Visitor'ın elemanları ziyaret etmesi için üst seviye bir arayüz sunabilir.
  - Bir Composite ya da liste, set gibi bir koleksiyon olabilir.

### Collaborations

- Client bir ConcreteVisitor oluşturur, ardından yapıyı dolaşarak her elemanı onunla ziyaret eder.
- Ziyaret edilen eleman, visitor'ın kendi sınıfına karşılık gelen operasyonunu çağırır. Visitor gerektiğinde durumuna erişebilsin diye kendisini argüman olarak verir.

### Consequences

1. Yeni operasyon eklemek kolaylaşır.\
   Yeni bir visitor yazmak yeter. İşlev sınıflara dağılmış olsaydı her sınıfı değiştirmek gerekirdi.
2. İlgili operasyonlar toplanır, ilgisizler ayrılır.\
   İlgili davranış tek bir visitor'da, ilgisiz davranışlar ayrı visitor alt sınıflarında durur. Hem elemanlar hem algoritmalar sadeleşir; algoritmaya özgü veri yapıları visitor içinde gizlenebilir.
3. Yeni ConcreteElement eklemek zordur.\
   Her yeni eleman, Visitor'a yeni bir soyut operasyon ve her ConcreteVisitor'a bir gerçekleştirim ekletir. Bazen Visitor'da varsayılan bir gerçekleştirim verilebilir, ama bu istisnadır.\
   Asıl soru şudur: algoritmalar mı daha sık değişecek, yapıyı oluşturan sınıflar mı? Sınıflar sabit, operasyonlar değişkense Visitor uygundur.
4. Farklı sınıf hiyerarşilerini ziyaret edebilir.\
   Iterator, elemanların ortak bir üst tipi (Item) olmasını gerektirir. Visitor'da bu kısıt yoktur: VisitMyType(MyType) ve VisitYourType(YourType) aralarında kalıtım ilişkisi olmayan tiplerle çalışabilir.
5. Durum biriktirebilir.\
   Visitor, elemanları gezerken durum toplayabilir. Aksi halde bu durum ek argümanlarla taşınır ya da global değişkenlerde tutulurdu.
6. Kapsüllemeyi (encapsulation) bozabilir.\
   Visitor'ın işini yapabilmesi için ConcreteElement arayüzü yeterince zengin olmalıdır. Bu da çoğu zaman iç duruma erişen public operasyonlar açmaya zorlar.

### Related Patterns

- Composite (163): Visitor, Composite ile tanımlanmış bir yapı üzerinde operasyon uygulamak için kullanılabilir.
- Interpreter (243): Yorumlama işini Visitor üstlenebilir.
