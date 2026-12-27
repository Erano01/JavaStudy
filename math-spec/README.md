# Math-Spec

Matematiği bir dil olarak öğrendiğim ve kullandığım çalışma modülü. Buradaki asıl konu Java değil; Java projelerimdeki
algoritma ve tasarımların **ne yapması gerektiğini kesin olarak yazmak (spec)**, doğruluğunu göstermek ve başkasına doğru aktarmak.

**Invariant:** Sistem hangi adımı atarsa atsın, ulaşılabilen her durumda doğru kalması gereken kural.
Örneğin bounded buffer'da `0 ≤ size ≤ capacity`. Loop invariant ise döngünün her turunun başında ve sonunda doğru olan kuraldır.

## Hangi araç ne için?

| Araç | Cevapladığı soru | Java projelerimdeki yeri |
|---|---|---|
| **Lean** | Bu algoritma *her* girdi için doğru mu? | Algoritmayı modelleyip invariant'larını (ör. loop invariant) ve sonucunun doğruluğunu ispatlamak |
| **TLA+** | Bu tasarım, olası *tüm* çalışma sıralarında invariant'larını koruyor mu? | Concurrent tasarımları modelleyip agresif optimizasyonların invariant'ları bozup bozmadığını denetlemek |
| **LaTeX** | Bunu başka bir insana nasıl doğru anlatırım? | Algoritmayı, invariant'larını ve ispatını okunabilir bir belgeye dökmek |

Lean ve TLA+ doğruluğu makineye denetletir; LaTeX hiçbir şeyi denetlemez, insana anlatır.

ASCII ise ayrı bir araç değil, matematik sembollerini düz klavye karakterleriyle yazma biçimidir (`∧` → `/\`, `∈` → `\in`, `≤` → `<=`).
TLA+ spec'leri böyle yazılır; Java yorumları ve commit mesajları gibi LaTeX'in render edilmediği yerlerde de işe yarar.

## Kaynaklar

- Lean: [Theorem Proving in Lean 4](https://lean-lang.org/theorem_proving_in_lean4/)
- TLA+: [Leslie Lamport'un TLA+ sayfası](https://lamport.azurewebsites.net/tla/tla.html)
- LaTeX: [Learn LaTeX](https://www.learnlatex.org/)
