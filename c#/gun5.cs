Console.Write("Bir değer giriniz"); // Kullanıcıdan bir sayı ister (WriteLine değil Write: imleç aynı satırda kalır)
int sayi1 = Convert.ToInt32(Console.ReadLine()); // Yazılan metni tam sayıya çevirir 
int toplam = 0; // Toplamı tutacak değişken
for (int i = 0; i <= sayi1; i++) // i, 0'dan kullanıcının girdiği sayıya kadar (kendisi dahil) döner
{
    toplam += i; // Her turda i'yi toplama ekler (0+1+2+...+sayi1)
}
Console.WriteLine("\nToplam:" + toplam); // 0'dan sayi1'e kadar olan sayıların toplamını yazar
toplam = 0; // Toplamı sıfırlar, ikinci hesap için
do // DO-WHILE: önce bloğu çalıştırır, koşulu sonda kontrol eder
{
    toplam += sayi1; // sayi1'in o anki değerini toplama ekler
    sayi1++; // sayi1'i 1 artırır
} while (sayi1 > 0); // Koşul: sayi1 > 0. DİKKAT: sayi1 sürekli arttığı için koşul hiç bozulmaz, int sınırını aşıp negatife dönene kadar (yaklaşık 2 milyar tur) döner
Console.WriteLine(" " + toplam); // Son toplamı yazar (taşma yüzünden anlamsız bir sayı çıkar)

/* ÖDEV: KULLANICININ GİRDİĞİ SAYIYA KADAR OLAN SAYILAR ARASINDA ASAL OLAN SAYILARI YAZDIR
   Çözümü gun5_odev1.cs dosyasında. */
