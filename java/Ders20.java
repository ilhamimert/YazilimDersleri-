// SORU: Kullanicidan eleman sayisini alin, diziyi 0-9 arasi rastgele sayilarla doldurun. Aranan sayinin dizide kac kez gectigini metotla (aranan_adet) bulup yazdirin.
import java.util.Random;
import java.util.Scanner;

public class Ders20
{
    public static int aranan_adet(int[] dizi, int aranan)
    {
        int adet = 0;
        for (int i = 0; i < dizi.length; i++)
        {
            if (dizi[i] == aranan)
            {
                adet++;
            }
        }
        return adet;
    }

    public static void main(String[] args)
    {
        Scanner oku = new Scanner(System.in);
        Random rnd = new Random();
        System.out.print("\nEleman sayisini giriniz: ");
        int eleman_sayisi = oku.nextInt();
        int[] dizi = new int[eleman_sayisi];
        for (int i = 0; i < dizi.length; i++)
        {
            dizi[i] = rnd.nextInt(10);
        }
        System.out.print("\nAradiginiz sayiyi ....: ");
        int ara = oku.nextInt();
        System.out.print("\nAradiginiz sayi " + ara + " dizide " + aranan_adet(dizi, ara) + " adet vardir.");
    }
}
