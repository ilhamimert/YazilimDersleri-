// SORU: Kullanicidan 4x4 boyutunda bir matris alin. Matristeki en buyuk degeri ve bu degerin bulundugu satir/sutun konumlarini yazdirin.
import java.util.Scanner;

public class Soru41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matris = new int[4][4];

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("[" + i + "][" + j + "]: ");
                matris[i][j] = sc.nextInt();
            }
        }

        int enBuyuk = matris[0][0];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (matris[i][j] > enBuyuk) {
                    enBuyuk = matris[i][j];
                }
            }
        }

        System.out.println("En buyuk deger: " + enBuyuk);
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (matris[i][j] == enBuyuk) {
                    System.out.println("Satir: " + i + " Sutun: " + j);
                }
            }
        }
    }
}
