// SORU: Kullanicidan eleman sayisini alin. Dizi elemanlarini 1-6 arasi rastgele (zar) sayilarla doldurun, bubble sort ile kucukten buyuge siralayip yazdirin.
import java.util.Random;
import java.util.Scanner;

public class Ders14 {
    public static void main(String[] args) {

        Random r = new Random();
        Scanner oku = new Scanner(System.in);
        System.out.print("\nEleman Sayisini Giriniz.. : ");
        int eleman = oku.nextInt();
        int [] dizi = new int[eleman];
        
        for (int i = 0; i < dizi.length; i++)
        {
            dizi[i] = r.nextInt(6) + 1;
        }

        for (int i = 0; i < dizi.length - 1; i++) {
            for (int j = 0; j < dizi.length - 1 - i; j++) {
                if (dizi[j] > dizi[j + 1]) {
                    int temp = dizi[j];
                    dizi[j] = dizi[j + 1];
                    dizi[j + 1] = temp;
                }
            }
        }

        for (int i = 0; i < dizi.length; i++)
        {
            System.out.print(dizi[i] + " ");
        }

    }
}
