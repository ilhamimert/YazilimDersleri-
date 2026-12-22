// SORU: Kullanicidan bir sayi alin. do-while dongusu ile 1'den bu sayiya kadar olan sayilari yazdirin.
import java.util.Scanner;
public class Ders5

{
    public static void main(String[] args)
    {
        int sayi,tmp=1;
        Scanner oku = new Scanner(System.in);
        System.out.print("\nbir sayi giriniz: ");
        sayi = oku.nextInt();
        System.out.println();
        do
        {
            if(sayi>=1)
            {
                System.out.print(tmp+" ");
                tmp++;
            }
        } while(tmp<=sayi);
    }
}
