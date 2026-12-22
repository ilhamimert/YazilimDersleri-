// SORU: Kullanicidan 3x3 boyutunda bir matris alin. Matrisin sihirli kare olup olmadigini kontrol edin (1-9 arasi sayilar birer kez kullanilmali, tum satir/sutun/kosegen toplamlari 15 olmali).
import java.util.Scanner;

public class Soru48 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matris = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("[" + i + "][" + j + "]: ");
                matris[i][j] = sc.nextInt();
            }
        }

        boolean sihirli = true;

        for (int sayi = 1; sayi <= 9; sayi++) {
            int sayac = 0;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (matris[i][j] == sayi) {
                        sayac++;
                    }
                }
            }
            if (sayac != 1) {
                sihirli = false;
            }
        }

        for (int i = 0; i < 3; i++) {
            int satirToplam = 0;
            int sutunToplam = 0;
            for (int j = 0; j < 3; j++) {
                satirToplam += matris[i][j];
                sutunToplam += matris[j][i];
            }
            if (satirToplam != 15 || sutunToplam != 15) {
                sihirli = false;
            }
        }

        int kosegen1 = matris[0][0] + matris[1][1] + matris[2][2];
        int kosegen2 = matris[0][2] + matris[1][1] + matris[2][0];
        if (kosegen1 != 15 || kosegen2 != 15) {
            sihirli = false;
        }

        if (sihirli) {
            System.out.println("Sihirli karedir.");
        } else {
            System.out.println("Sihirli kare degildir.");
        }
    }
}
