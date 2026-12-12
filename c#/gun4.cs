internal class Program // Programı içeren sınıf (class). internal: sadece bu proje içinden erişilebilir
{
    private static void Main(string[] args) // Programın giriş noktası, çalıştırınca ilk burası çalışır
    {
        int sayisi= 15; // Döngülerin duracağı sınır değeri
        int i = 0; // Döngü sayacı, 0'dan başlıyor
        while (i < sayisi) // WHILE: koşul BAŞTA kontrol edilir, i < 15 olduğu sürece döner
        {
           i++; // Önce sayacı 1 artırır (0 -> 1)
           Console.WriteLine(i +  " "); // Sonra yazdırır. Çıktı: 1, 2, 3 ... 15 (her biri alt satırda)
        }
        Console.WriteLine("\n--------------"); // Ayırıcı çizgi. \n: önce boş satır bırakır
        i =0; // Sayacı sıfırlar; yoksa i zaten 15 olduğu için sonraki döngü baştan başlamazdı
        do // DO-WHILE: önce bloğu çalıştırır, koşulu SONDA kontrol eder (en az 1 kez çalışır)
        {
            i++; // Sayacı 1 artırır
            Console.WriteLine(i + " "); // Yazdırır. Çıktı: 1, 2, 3 ... 15
        } while (i < sayisi); // Koşul doğruysa başa döner, yanlışsa çıkar
        Console.WriteLine("\n--------------"); // Yine ayırıcı çizgi
        for (i = 0; i < sayisi; i++) // FOR: başlangıç (i=0), koşul (i<15) ve artırma (i++) tek satırda
        {
            Console.WriteLine(i + " "); // Önce yazdırır, i++ tur sonunda çalışır. Çıktı: 0, 1, 2 ... 14 (0'dan başladığı için 15 yazılmaz)
        }
    }
}

// GENEL ÖZET (gun4): Üç döngü türünü (while, do-while, for) karşılaştırır.
// while ve do-while 1-15 yazar, for ise 0-14 yazar.
