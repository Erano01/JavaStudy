# Math-Spec

Matematiği bir dil olarak öğrendiğim ve kullandığım çalışma modülü. Buradaki asıl konu Java değil; Java projelerimdeki
algoritma ve tasarımların **ne yapması gerektiğini kesin olarak yazmak (spec)**, doğruluğunu göstermek ve başkasına doğru aktarmak.

**Invariant:** Sistem hangi adımı atarsa atsın, ulaşılabilen her durumda doğru kalması gereken kural.
Örneğin bounded buffer'da `0 ≤ size ≤ capacity`. Loop invariant ise döngünün her turunun başında ve sonunda doğru olan kuraldır.

## Hangi araç ne için?

| Araç | Türü | Cevapladığı soru | Java projelerimdeki yeri |
|---|---|---|---|
| **Lean** | Proof system ve programlama dili | Bu algoritma *her* girdi için doğru mu? | Algoritmayı modelleyip invariant'larını (ör. loop invariant) ve sonucunun doğruluğunu ispatlamak |
| **TLA+** | Spec dili | Bu tasarım tam olarak ne yapmalı? | Concurrent tasarımların durumlarını, adımlarını ve invariant'larını yazmak |
| **TLC** | TLA+ için model checker | Bu spec, sonlu bir modelin *tüm* çalışma sıralarında invariant'larını koruyor mu? | Agresif optimizasyonların invariant'ları bozup bozmadığını denetlemek |
| **TLAPS** | TLA+ için proof system | Bu spec, modelin boyutu ne olursa olsun invariant'larını koruyor mu? | TLC'nin sonlu modeli yetmediğinde tasarımın doğruluğunu ispatlamak |
| **LaTeX** | Belge hazırlama dili | Bunu başka bir insana nasıl doğru anlatırım? | Algoritmayı, invariant'larını ve ispatını okunabilir bir belgeye dökmek |

- **TLA+, TLC ve TLAPS bağı:** Spec TLA+ ile yazılır, TLA+ kendi başına bir şey denetlemez. Aynı spec'i TLC durumları gezerek, TLAPS ise yazılan ispatı denetleyerek doğrular: **TLC dener, TLAPS ispatlar.**
- **Lean ve TLAPS bağı:** İkisi de proof system'dir; ispatı insan yazar, makine denetler. Lean genel amaçlıdır, TLAPS yalnızca TLA+ spec'leri içindir.
- **LaTeX** hiçbir şeyi denetlemez, insana anlatır.

### ASCII gösterim

ASCII ayrı bir araç değil, matematik sembollerini düz klavye karakterleriyle yazma biçimidir (`∧` → `/\`, `∈` → `\in`, `≤` → `<=`).
TLA+ spec'leri böyle yazılır; Java yorumları ve commit mesajları gibi LaTeX'in render edilmediği yerlerde de işe yarar.

## Kaynaklar

- Lean: [Theorem Proving in Lean 4](https://lean-lang.org/theorem_proving_in_lean4/)
- TLA+: [Leslie Lamport'un TLA+ sayfası](https://lamport.azurewebsites.net/tla/tla.html)
- LaTeX: [Learn LaTeX](https://www.learnlatex.org/)
