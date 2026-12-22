// SORU: Kullanicidan 3x4 boyutunda bir matris alin. Her satirin toplamini yazdirin ve toplami en yuksek olan satiri bulun.
import java.util.Scanner;

public class Soru37 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matris = new int[3][4];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("[" + i + "][" + j + "]: ");
                matris[i][j] = sc.nextInt();
            }
        }

        int enBuyuk = 0;
        int satir = 0;
        for (int i = 0; i < 3; i++) {
            int toplam = 0;
            for (int j = 0; j < 4; j++) {
                toplam += matris[i][j];
            }
            System.out.println(i + ". satir toplami: " + toplam);

            if (i == 0 || toplam > enBuyuk) {
                enBuyuk = toplam;
                satir = i;
            }
        }
        System.out.println("En yuksek toplam " + satir + ". satirda: " + enBuyuk);
    }
}
