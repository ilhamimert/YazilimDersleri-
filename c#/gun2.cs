double a; // Ondalıklı sayı tutabilen (double) a değişkeni tanımlanıyor, henüz değer verilmedi
Console.WriteLine("Bir Değer Giriniz ....."); // Kullanıcıya ne yapması gerektiğini söyler
a = Convert.ToDouble(Console.ReadLine()); // Klavyeden yazılan metni okur (ReadLine), sayıya çevirir (ToDouble), a'ya atar
// Not: Kullanıcı sayı olmayan bir şey yazarsa program FormatException ile çöker
if (a > 100) // 1. durum: girilen sayı 100'den büyükse
{
    a /= 100; // a = a / 100 ile aynı: a'yı 100'e böler (örn. 500 -> 5)
    Console.WriteLine("\na = " + a); // \n: önce boş satır bırakır, sonra yeni a değerini yazar
}
else if (a < 100) // 2. durum: girilen sayı 100'den küçükse
{
    a += 100; // a = a + 100 ile aynı: a'ya 100 ekler (örn. 30 -> 130)
    Console.WriteLine("a = " + a); // yeni a değerini yazar
}
else // 3. durum: ne büyük ne küçük, yani tam 100'e eşitse
{
    a %= 7; // a = a % 7 ile aynı: mod alma, 7'ye bölümünden kalanı bulur (100 % 7 = 2)
    Console.WriteLine("a = " + a); // kalan değeri yazar
}

// GENEL ÖZET (gun2): Kullanıcıdan sayı alır, 100 ile karşılaştırır ve duruma göre
// bölme (/=), toplama (+=) veya mod alma (%=) işlemi yapar. Atama operatörlerinin kısa yazımı öğretiliyor.
