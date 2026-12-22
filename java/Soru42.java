// SORU: Kullanicidan 3x3 boyutunda bir matris alin. Matrisin simetrik olup olmadigini (a[i][j] == a[j][i]) kontrol edip sonucu yazdirin.
import java.util.Scanner;

public class Soru42 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matris = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("[" + i + "][" + j + "]: ");
                matris[i][j] = sc.nextInt();
            }
        }

        boolean simetrik = true;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (matris[i][j] != matris[j][i]) {
                    simetrik = false;
                }
            }
        }

        if (simetrik) {
            System.out.println("Matris simetriktir.");
        } else {
            System.out.println("Matris simetrik degildir.");
        }
    }
}
