// SORU: Kullanicidan 10 tane sayi alip diziye kaydedin. Girilen sayilarin toplamini ve ortalamasini ekrana yazdirin.
import java.util.Scanner;

public class SinavSoru4 {
    public static void main(String[] args) {
        Scanner oku = new Scanner(System.in);
        int[] dizi = new int[10];
        int toplam = 0;
        double ortalama = 0;

        for (int i = 0; i < 10; i++) {
            System.out.print("\n" + (i + 1) + ". sayiyi giriniz... : ");
            dizi[i] = oku.nextInt();
            toplam += dizi[i];
        }

        ortalama = (double) toplam / 10;
        System.out.println("\nGirilen sayilarin toplami : " + toplam);
        System.out.println("\nGirilen sayilarin ortalamasi : " + ortalama);
    }
}
