// SORU: Konsolda iki kisilik XOX (Tic-Tac-Toe) oyunu yazin. 3x3 tahtada oyuncular sirayla X ve O koyar; gecersiz/dolu hucre kontrolu yapilir, kazanan veya beraberlik ilan edilir.
import java.util.Scanner;

public class Soru45 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] tahta = new char[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tahta[i][j] = '-';
            }
        }

        char oyuncu = 'X';
        int hamle = 0;
        boolean kazandi = false;

        while (hamle < 9 && !kazandi) {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.print(tahta[i][j] + " ");
                }
                System.out.println();
            }

            System.out.print(oyuncu + " - satir (1-3): ");
            while (!sc.hasNextInt()) {
                System.out.print("Sayi giriniz: ");
                sc.next();
            }
            int satir = sc.nextInt() - 1;

            System.out.print(oyuncu + " - sutun (1-3): ");
            while (!sc.hasNextInt()) {
                System.out.print("Sayi giriniz: ");
                sc.next();
            }
            int sutun = sc.nextInt() - 1;

            if (satir < 0 || satir > 2 || sutun < 0 || sutun > 2) {
                System.out.println("Gecersiz konum!");
            } else if (tahta[satir][sutun] != '-') {
                System.out.println("Bu hucre dolu!");
            } else {
                tahta[satir][sutun] = oyuncu;
                hamle++;

                for (int i = 0; i < 3; i++) {
                    if (tahta[i][0] == oyuncu && tahta[i][1] == oyuncu && tahta[i][2] == oyuncu) {
                        kazandi = true;
                    }
                    if (tahta[0][i] == oyuncu && tahta[1][i] == oyuncu && tahta[2][i] == oyuncu) {
                        kazandi = true;
                    }
                }
                if (tahta[0][0] == oyuncu && tahta[1][1] == oyuncu && tahta[2][2] == oyuncu) {
                    kazandi = true;
                }
                if (tahta[0][2] == oyuncu && tahta[1][1] == oyuncu && tahta[2][0] == oyuncu) {
                    kazandi = true;
                }

                if (!kazandi) {
                    if (oyuncu == 'X') {
                        oyuncu = 'O';
                    } else {
                        oyuncu = 'X';
                    }
                }
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(tahta[i][j] + " ");
            }
            System.out.println();
        }

        if (kazandi) {
            System.out.println("Kazanan: " + oyuncu);
        } else {
            System.out.println("Berabere!");
        }
    }
}
