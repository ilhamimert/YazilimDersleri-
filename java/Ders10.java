// SORU: Sayi tahmin oyunu: Bilgisayar 1-100 arasi bir sayi tutsun, kullanici ipuclariyla (daha buyuk/daha kucuk) bulana kadar tahmin etsin; kacinci tahminde bildigini yazdirin.
import java.util.Random;
import java.util.Scanner;
public class Ders10
{
    public static void main(String[] args)
    {
        final int ALT_SINIR = 1;
        final int UST_SINIR = 100;

        Scanner oku = new Scanner(System.in);
        Random rastgele = new Random();

        int tutulanSayi = rastgele.nextInt(UST_SINIR - ALT_SINIR + 1) + ALT_SINIR;
        int tahmin;
        int tahminSayisi = 0;

        System.out.println(ALT_SINIR + " ile " + UST_SINIR + " arasinda bir sayi tuttum, bil bakalim!");

        do
        {
            System.out.print("\nTahmininiz: ");
            tahmin = oku.nextInt();
            tahminSayisi++;

            if(tahmin < tutulanSayi)
            {
                System.out.println("Daha BUYUK bir sayi soyle.");
            }
            else if(tahmin > tutulanSayi)
            {
                System.out.println("Daha KUCUK bir sayi soyle.");
            }
        }
        while(tahmin != tutulanSayi);

        System.out.println("\nTebrikler! Sayi: " + tutulanSayi);
        System.out.println(tahminSayisi + ". tahminde bildin!");
    }
}
