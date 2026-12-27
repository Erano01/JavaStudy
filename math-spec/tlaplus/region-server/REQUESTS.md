// Bu görev AI tarafından yazıldı, zor bir TLA+ ve JCiP ödevi olarak. AI'dan yardım almadan "/spec" klasöründe TLA+ spec'i yazılacak ve sonrasında Java implementasyonu JCiP de edinilen Concurrency internal bilgileri ile kodlanacak. 
// AI-generated verilen görev aşağıda :

# Proje: Pazar Meydanı

Ben oyunun sahibiyim, sen engine ve server'ı yapıyorsun. Ne istediğimi yazdım, nasıl yapacağına sen karar vereceksin.

## Oyun

Kuş bakışı, 2D, çok kalabalık bir ticaret dünyası. Oyuncular gezer, yerden item toplar, takas yapar, dövüşür. Ölen oyuncunun item'ları yere düşer.

Oyunun bütün değeri ekonomisinde. Tek bir item kopyalanırsa ekonomi çöker, oyuncular gider.

## Dünya

- 1024 x 1024 birim, 4 x 4 = 16 eşit bölge
- 1.000 oyuncu (şimdilik hepsi bot)
- Başlangıçta 5.000 item, her birinin benzersiz ID'si var
- Oyun sırasında yeni item oluşmaz, item yok olmaz
- Saniyede 20 tick
- Network yok, her şey tek process'te

## Oyun kuralları

1. Oyuncu tick başına en fazla 1 birim yürür, bölge sınırını fark etmeden geçer.
2. 2 birim yakınındaki item'ı alabilir. Envanter 20 item'lıktır.
3. 5 birim yakınındaki oyuncuyla takas yapabilir. Takas ya tamamen olur ya hiç olmaz.
4. 3 birim yakınındaki oyuncuya vurabilir. 100 can, vuruş başına 10 hasar.
5. Ölen oyuncunun item'ları olduğu yere düşer. Oyuncu 5 saniye sonra rastgele bir yerde doğar.
6. Bölge sınırı bu kuralların hiçbirini değiştirmez.

## Ekranda görmek istediklerim (LWJGL)

- Oyuncular nokta, item'lar küçük kare, bölge sınırları çizgi
- Bölgenin rengi tick süresine göre: yeşil < 25 ms, sarı < 50 ms, kırmızı >= 50 ms
- Mouse ile kaydırma ve zoom
- Bir oyuncuya tıklayınca canı ve envanteri
- L tuşu: mouse'un altındaki bölgeye tick başına 200 ms yapay yük bindirir, tekrar basınca kaldırır
- Köşede toplam item sayısı. Her zaman 5.000 yazmalı.
- Ekran 60 FPS akmalı. Sunucu yavaşlasa bile ekran donmamalı, ekran yavaşlasa bile sunucu etkilenmemeli.

## Teslimatlar

Her teslimat çalışır halde gelsin, bitmeden sonrakine geçme.

1. **Yaşayan dünya:** Tek thread, penceresiz. Botlar gezer, item toplar. Konsola saniyede bir tick süresi ve item sayısı yazılır.
2. **Ekran:** LWJGL penceresi, dünyayı canlı gösterir.
3. **Paralel bölgeler:** Bölgeler ayrı ayrı tick'lenir, oyuncular sınırı geçer.
4. **Ekonomi:** Takas, dövüş, ölüm. Sınırın iki yanındaki oyuncular arasında da çalışır.
5. **Dayanıklılık:** Kapatınca dünya kaydedilir, açınca aynı yerden devam eder.

## Kabul testi

- 1.000 bot 10 dakika çalışır. Sonunda 5.000 item var, hepsinin ID'si benzersiz, her birinin tek bir yeri var.
- L ile bir bölge kırmızıya döner, diğer 15'i yeşil kalır (en az 4 çekirdekli makinede).
- Test sırasında rastgele bir anda normal şekilde kapatılıp açılır, item sayısı yine 5.000'dir.
- Sunucu hiçbir durumda donmaz.

## Bilerek yazmadıklarım

Bazı kuralları eksik bıraktım. Kod yazmadan önce bul ve bana sor.

## İlk işin

1. teslimata başlamadan önce bana eksik bulduğun kuralları yaz.