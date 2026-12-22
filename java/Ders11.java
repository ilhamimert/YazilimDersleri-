// SORU: Kullanicidan bir sayi (n) alin. Ic ice for dongusuyle n x n boyutunda X'lerden olusan bir kare cizin.
import java.util.Scanner;
public class Ders11
{
    public static void main(String[] args)
    {
        Scanner oku = new Scanner(System.in);
        System.out.print("\nBir Sayi Giriniz... : ");
        int sayi = oku.nextInt();

        for (int i = 0; i < sayi; i++)
        {
            for (int j = 0; j < sayi; j++)
            {
                System.out.print("X ");
            }
            System.out.println();
        }
    }
}
