// SORU: Kullanicidan eleman sayisini alin, diziyi 0-99 arasi rastgele sayilarla doldurun. Dizideki en buyuk ve en kucuk elemani metotlarla bulup yazdirin.
import java.util.Random;
import java.util.Scanner;

public class Ders22
{
    public static int enBuyuk(int[] dizi)
    {
        int enb = dizi[0];
        for (int i = 1; i < dizi.length; i++)
        {
            if (dizi[i] > enb)
            {
                enb = dizi[i];
            }
        }
        return enb;
    }

    public static int enKucuk(int[] dizi)
    {
        int enk = dizi[0];
        for (int i = 1; i < dizi.length; i++)
        {
            if (dizi[i] < enk)
            {
                enk = dizi[i];
            }
        }
        return enk;
    }

    public static void main(String[] args)
    {
        Scanner oku = new Scanner(System.in);
        Random rnd = new Random();
        System.out.print("\nEleman sayisini giriniz: ");
        int elemanSayisi = oku.nextInt();

        if (elemanSayisi <= 0)
        {
            System.out.print("\nEleman sayisi 0'dan buyuk olmalidir.");
            oku.close();
            return;
        }

        int[] dizi = new int[elemanSayisi];
        System.out.print("\nDizi elemanlari : ");
        for (int i = 0; i < dizi.length; i++)
        {
            dizi[i] = rnd.nextInt(100);
            System.out.print(dizi[i] + " ");
        }

        System.out.print("\nEn buyuk eleman : " + enBuyuk(dizi));
        System.out.print("\nEn kucuk eleman : " + enKucuk(dizi));
        oku.close();
    }
}
