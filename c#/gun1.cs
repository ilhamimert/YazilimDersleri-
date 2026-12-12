using System.ComponentModel.Design; // Bu using satırı kullanılmıyor, silinse de program aynı çalışır


int a = 5; // a adında tam sayı (int) değişkeni oluşturuluyor ve değeri 5 yapılıyor
 if (a > 5) // 1. koşul: a, 5'ten büyük mü? (5 > 5 yanlış, bu blok atlanır)
 {
        Console.WriteLine("a sayisi 5`den büyüktür ******"); // a > 5 doğru olsaydı bu yazılırdı
 }
        else if (a < 5) // 2. koşul: ilki yanlışsa a, 5'ten küçük mü? (5 < 5 yanlış, bu da atlanır)
 {
 Console.WriteLine("a sayisi 5`den küçüktür ******"); // a < 5 doğru olsaydı bu yazılırdı
 }
        else // Yukarıdaki ikisi de yanlışsa, geriye tek ihtimal kalır: a == 5
 {
 Console.WriteLine("a sayisi 5`e eşittir ******"); // ÇALIŞAN BLOK: ekrana "a sayisi 5`e eşittir ******" yazar
 }

int b = 0; // b değişkeni oluşturuluyor ve değeri 0 yapılıyor
switch (b) // b'nin değerine bakıp uygun case'e atlar (çok seçenekli if-else yerine kullanılır)
{
    case 1: Console.WriteLine("a=1"); break; // b 1 ise yazar; break: switch'ten çıkar
    case 2: Console.WriteLine("a=2"); break; // b 2 ise yazar
    case 3: Console.WriteLine("a=3"); break; // b 3 ise yazar
    case 4: Console.WriteLine("a=4"); break; // b 4 ise yazar
    case 5: Console.WriteLine("a=5"); break; // b 5 ise yazar
    default: Console.WriteLine("Hiç Biri Çalışmadı ****"); break; // Hiçbir case uymazsa çalışır. b=0 olduğu için BU ÇALIŞIR
    // Not: mesajlarda "a=" yazıyor ama switch'in baktığı değişken b
}

// GENEL ÖZET (gun1): if / else if / else ile koşullu dallanma ve switch-case ile çok seçenekli kontrol.
// Not: Bu dosyada "static void Main" yok. C# 9+ "top-level statements" özelliği sayesinde kod doğrudan yazılabiliyor.
