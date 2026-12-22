// SORU: 4x5 koltuklu bir sinema salonu icin menulu rezervasyon programi yazin: 1-Goruntule, 2-Rezervasyon, 3-Iptal, 4-Istatistik (dolu/bos/doluluk orani), 5-Cikis.
import java.util.Scanner;

public class Soru50 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean[][] dolu = new boolean[4][5];
        int secim = 0;

        while (secim != 5) {
            System.out.println("\n1-Goruntule 2-Rezervasyon 3-Iptal 4-Istatistik 5-Cikis");
            System.out.print("Seciminiz: ");
            while (!sc.hasNextInt()) {
                System.out.print("Sayi giriniz: ");
                sc.next();
            }
            secim = sc.nextInt();

            switch (secim) {
                case 1:
                    for (int i = 0; i < 4; i++) {
                        for (int j = 0; j < 5; j++) {
                            if (dolu[i][j]) {
                                System.out.print("X ");
                            } else {
                                System.out.print("O ");
                            }
                        }
                        System.out.println();
                    }
                    break;

                case 2:
                case 3:
                    System.out.print("Satir (1-4): ");
                    while (!sc.hasNextInt()) {
                        System.out.print("Sayi giriniz: ");
                        sc.next();
                    }
                    int satir = sc.nextInt() - 1;

                    System.out.print("Sutun (1-5): ");
                    while (!sc.hasNextInt()) {
                        System.out.print("Sayi giriniz: ");
                        sc.next();
                    }
                    int sutun = sc.nextInt() - 1;

                    if (satir < 0 || satir > 3 || sutun < 0 || sutun > 4) {
                        System.out.println("Gecersiz koltuk!");
                    } else if (secim == 2) {
                        if (dolu[satir][sutun]) {
                            System.out.println("Koltuk zaten dolu!");
                        } else {
                            dolu[satir][sutun] = true;
                            System.out.println("Rezervasyon yapildi.");
                        }
                    } else {
                        if (dolu[satir][sutun]) {
                            dolu[satir][sutun] = false;
                            System.out.println("Rezervasyon iptal edildi.");
                        } else {
                            System.out.println("Koltuk zaten bos!");
                        }
                    }
                    break;

                case 4:
                    int sayac = 0;
                    for (int i = 0; i < 4; i++) {
                        for (int j = 0; j < 5; j++) {
                            if (dolu[i][j]) {
                                sayac++;
                            }
                        }
                    }
                    System.out.println("Dolu: " + sayac + " Bos: " + (20 - sayac));
                    System.out.println("Doluluk orani: %" + (sayac * 100 / 20));
                    break;

                case 5:
                    System.out.println("Cikis yapildi.");
                    break;

                default:
                    System.out.println("Gecersiz secim!");
            }
        }
    }
}
