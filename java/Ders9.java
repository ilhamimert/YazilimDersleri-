// SORU: Kullanicidan bir sayi alin. Bu sayi adedince 1-99 arasi rastgele sayi uretip ekrana yazdirin.
import java.util.Random;
import java.util.Scanner;

public class Ders9 {
    public static void main(String[] args)
    {
        Random r = new Random();
        Scanner oku = new Scanner(System.in);
        System.out.print("\nBir Sayi Giriniz... : ");
        int sayi = oku.nextInt();
        int tmp;
        System.out.println();
        for (int i = 0; i < sayi; i++)
        {
            tmp = r.nextInt(99) +1;
            System.out.print(tmp + " ");
        }
    }
}
/*
sayi tahmin edip tutma oyunu assadada skor olcak algoritma bir sayi tututacak sonra  kacinci tahminde bildiğini ve skorunU YAZACAK
*/