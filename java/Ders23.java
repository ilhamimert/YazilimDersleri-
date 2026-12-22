// SORU: Kullanicidan bir sayi alin. 1 ile bu sayi arasindaki mukemmel sayilari (kendisi haric bolenlerinin toplami kendisine esit olan sayilar, ornek: 6) bulup yazdirin.
import java.util.Scanner;

public class Ders23
{
    // Mukemmel sayi: kendisi haric pozitif bolenlerinin toplami kendisine esit olan sayi (6 = 1 + 2 + 3)
    public static boolean mukemmelmi(int sayi)
    {
        if (sayi < 2)
        {
            return false;
        }
        int toplam = 0;
        for (int i = 1; i <= sayi / 2; i++)
        {
            if (sayi % i == 0)
            {
                toplam += i;
            }
        }
        return toplam == sayi;
    }

    public static void main(String[] args)
    {
        Scanner oku = new Scanner(System.in);
        System.out.print("\nBir sayi giriniz: ");
        int sayi = oku.nextInt();

        System.out.print("\n1 ile " + sayi + " arasindaki mukemmel sayilar:");
        for (int i = 1; i <= sayi; i++)
        {
            if (mukemmelmi(i))
            {
                System.out.print("\n" + i);
            }
        }
        oku.close();
    }
}
