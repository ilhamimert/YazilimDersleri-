// SORU: 5x5 boyutunda bir mayin tarlasi olusturun. 5 mayini rastgele yerlestirin (*), diger hucrelere komsu mayin sayisini yazin ve tarlayi ekrana basin.
import java.util.Random;

public class Soru49 {
    public static void main(String[] args) {
        Random rnd = new Random();
        int[][] matris = new int[5][5];

        int mayin = 0;
        while (mayin < 5) {
            int satir = rnd.nextInt(5);
            int sutun = rnd.nextInt(5);
            if (matris[satir][sutun] != -1) {
                matris[satir][sutun] = -1;
                mayin++;
            }
        }

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (matris[i][j] != -1) {
                    int sayac = 0;
                    for (int x = i - 1; x <= i + 1; x++) {
                        for (int y = j - 1; y <= j + 1; y++) {
                            if (x >= 0 && x < 5 && y >= 0 && y < 5) {
                                if (matris[x][y] == -1) {
                                    sayac++;
                                }
                            }
                        }
                    }
                    matris[i][j] = sayac;
                }
            }
        }

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (matris[i][j] == -1) {
                    System.out.print("* ");
                } else {
                    System.out.print(matris[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
}
