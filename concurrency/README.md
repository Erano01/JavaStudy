# Concurrency Study

# Theoric Materials
- JCiP Brian Goetz -> Java Concurrency in Practice Book

# Video Course Materials
- TLA+ Leslie Lamport -> https://www.youtube.com/playlist?list=PLWAv2Etpa7AOAwkreYImYt0gIpOdWQevD

# Usefull Tools/Programs/

| Araç | Türü | Cevapladığı soru | Java projelerimdeki yeri |
|---|---|---|---|
| **jcstress** | Concurrency test aracı | Bu kod parçası gerçek JVM ve CPU'da hangi sonuçları verebiliyor? | `volatile`, reordering ve lock-free kodu test etmek |
| **JMH** | Benchmark aracı | Bu kod ne kadar hızlı? | Lock'lu ve lock-free çözümlerin performansını karşılaştırmak |
| **JOL** | Bellek yerleşimi aracı | Bu nesne bellekte nasıl duruyor, ne kadar yer kaplıyor? | Nesne boyutunu ve false sharing ihtimalini incelemek |
| **VisualVM** | İzleme aracı ve profiler | Çalışan programda şu an ne oluyor? | Thread durumlarını, deadlock'u, CPU ve bellek kullanımını görmek |
| **TLA+ / TLC** | Spec dili ve model checker | Bu tasarım, sonlu bir modelin *tüm* çalışma sıralarında doğru mu? | Kod yazmadan önce tasarımın invariant'larını denetlemek |

TLC tasarımı, jcstress gerçek kodu denetler. jcstress'te hata çıkmaması, hata olmadığını kanıtlamaz.

Lean, TLAPS ve LaTeX için: [math-spec](../math-spec/README.md)

