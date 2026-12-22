// SORU: Kullanicidan bir sayi alin. 1 ile bu sayi arasindaki asal sayilari metotla (asalmi) bulup yazdirin.
import java.util.Scanner;

public class Ders21
{
    public static boolean asalmi(int sayi)
    {
        if (sayi < 2)
        {
            return false;
        }
        for (int i = 2; i < sayi; i++)
        {
            if (sayi % i == 0)
            {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args)
    {
        Scanner oku = new Scanner(System.in);
        System.out.print("\nBir sayi giriniz: ");
        int sayi = oku.nextInt();
        for(int i = 1; i <= sayi; i++)
        {
            if (asalmi(i)== true)
            {
                System.out.print("\n"+ i);
            }
        }
        oku.close();
    }
}
