import java.util.Scanner;

public class Ders7 
{
    public static void main(String[] args)
    {
        int sayi, toplam = 0;
        Scanner oku = new Scanner(System.in);
        System.out.print("\nBir Sayi Giriniz... : ");
        sayi = oku.nextInt();
        System.out.println();
        for (int i = 0; i <= sayi; i++)
        {
            toplam += i;
        }
        System.out.println("Toplam...: " + toplam);
    }
}
