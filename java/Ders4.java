// SORU: Kullanicidan bir sayi alin. while dongusu ile 1'den bu sayiya kadar olan sayilari yazdirin.
import java.util.Scanner;
public class Ders4

{
    public static void main(String[] args)
    {
        int sayi,tmp=1;
        Scanner oku = new Scanner(System.in);
        System.out.print("\nbir sayi giriniz: ");
        sayi = oku.nextInt();
        System.out.println();
        while(tmp<=sayi)
        {
        System.out.print(tmp+" ");
        tmp++;
        }
    }
}
