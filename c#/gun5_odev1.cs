Console.Write("Bir değer giriniz: ");
int sayi = Convert.ToInt32(Console.ReadLine());

// Asal sayıları döngü içinde ekrana yazdırıyoruz
for (int i = 2; i <= sayi; i++)
{
    int bolenSayisi = 0;
    for (int j = 1; j <= i; j++)
    {
        if (i % j == 0)
        {
            bolenSayisi++;
        }
    }
    if (bolenSayisi == 2)
    {
        Console.Write(i + " ");
    }
}
Console.WriteLine("\n\nYukaridaki sayilar " + sayi + " sayisina kadar olan asal sayilaridir.");