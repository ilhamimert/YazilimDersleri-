// SORU: Kullanicidan 10 tane sayi alip diziye kaydedin. Diziyi kucukten buyuge (bubble sort ile) siralayip ekrana yazdirin.
import java.util.Scanner;

public class Soru33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] dizi = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.print((i + 1) + ". sayi: ");
            dizi[i] = sc.nextInt();
        }

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9 - i; j++) {
                if (dizi[j] > dizi[j + 1]) {
                    int gecici = dizi[j];
                    dizi[j] = dizi[j + 1];
                    dizi[j + 1] = gecici;
                }
            }
        }

        System.out.println("Siralanmis dizi:");
        for (int i = 0; i < 10; i++) {
            System.out.print(dizi[i] + " ");
        }
    }
}
