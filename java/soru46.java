// SORU: 5x5 boyutunda 1-99 arasi rastgele sayilarla dolu bir matris olusturun. Her satirdaki cift sayi adedini, en yuksek satir toplamini ve tum matrisin genel ortalamasini yazdirin.
import java.util.Random;

public class soru46 {
    public static void main(String[] args) {
        Random rnd = new Random();
        int[][] matris = new int[5][5];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                matris[i][j] = rnd.nextInt(99) + 1;
                System.out.print(matris[i][j] + "\t");
            }
            System.out.println();
        }

        int genelToplam = 0;
        int enYuksek = 0;
        for (int i = 0; i < 5; i++) {
            int satirToplam = 0;
            int ciftSayisi = 0;
            for (int j = 0; j < 5; j++) {
                satirToplam += matris[i][j];
                if (matris[i][j] % 2 == 0) {
                    ciftSayisi++;
                }
            }
            System.out.println(i + ". satirdaki cift sayi adedi: " + ciftSayisi);

            genelToplam += satirToplam;
            if (satirToplam > enYuksek) {
                enYuksek = satirToplam;
            }
        }

        System.out.println("En yuksek satir toplami: " + enYuksek);
        System.out.println("Genel ortalama: " + (genelToplam / 25));
    }
}
