// SORU: Kullanicidan 10 tane sayi alip diziye kaydedin. Her farkli sayinin dizide kac kez bulundugunu ekrana yazdirin.
import java.util.Scanner;

public class Soru31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] dizi = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.print((i + 1) + ". sayi: ");
            dizi[i] = sc.nextInt();
        }

        for (int i = 0; i < 10; i++) {
            boolean oncedenVar = false;
            for (int j = 0; j < i; j++) {
                if (dizi[i] == dizi[j]) {
                    oncedenVar = true;
                }
            }

            if (!oncedenVar) {
                int sayac = 0;
                for (int j = 0; j < 10; j++) {
                    if (dizi[i] == dizi[j]) {
                        sayac++;
                    }
                }
                System.out.println(dizi[i] + " sayisi " + sayac + " kez var.");
            }
        }
    }
}
