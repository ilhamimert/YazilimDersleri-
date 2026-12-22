// SORU: Kullanicidan bir sayi alin. for dongusu ile 1'den bu sayiya kadar olan sayilari yazdirin.
import java.util.Scanner;
public class Ders6

{
    public static void main(String[] args)
    {
     int sayi;
        Scanner oku = new Scanner(System.in);
            System.out.print("\nbir sayi giriniz: ");
            sayi = oku.nextInt();
            System.out.println();
            for(int tmp=1;tmp<=sayi;tmp++)
            {
                System.out.print(tmp+" ");
            }   

    }
}
