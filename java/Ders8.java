// SORU: Kullanicidan bir sayi alin. Bu sayidan kucuk olan cift sayilari yazdirin.
import java.util.Scanner;

public class Ders8 {
    public static void main(String[] args)
    {
        Scanner oku = new Scanner(System.in);
        System.out.print("\nBir Sayi Giriniz... : ");
        int sayi = oku.nextInt();
        System.out.println();
        for (int i = 0; i < sayi; i++)
        {
            if (i % 2 == 0)
            {
                System.out.print(i + " ");
            }
        }
    }
}
