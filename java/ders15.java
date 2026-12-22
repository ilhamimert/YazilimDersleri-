// SORU: Kullanicidan 3 sayi alin ve metotlar kullanarak (sayiOku, siralaUcSayi, sonucYazdir) en buyuk, ortanca ve en kucuk sayiyi yazdirin.
import java.util.Scanner;

public class ders15 {

    static int sayiOku(Scanner oku, String mesaj) {
        System.out.print(mesaj);
        return oku.nextInt();
    }
    static int[] siralaUcSayi(int s1, int s2, int s3) {
        int enb, enk, ort;
        if (s1 > s2 && s1 > s3) {
            enb = s1;
            if (s2 > s3) {
                ort = s2;
                enk = s3;
            } else {
                ort = s3;
                enk = s2;
            }
        } else if (s2 > s1 && s2 > s3) {
            enb = s2;
            if (s1 > s3) {
                ort = s1;
                enk = s3;
            } else {
                ort = s3;
                enk = s1;
            }
        } else {
            enb = s3;
            if (s1 > s2) {
                ort = s1;
                enk = s2;
            } else {
                ort = s2;
                enk = s1;
            }
        }
        return new int[] {enb, ort, enk};
    }

    static void sonucYazdir(int[] sonuc) {
        System.out.println("\nEn buyuk : " + sonuc[0]);
        System.out.println("Ortanca  : " + sonuc[1]);
        System.out.println("En kucuk : " + sonuc[2]);
    }

    public static void main(String[] args) {
        Scanner oku = new Scanner(System.in);
        int s1 = sayiOku(oku, "\nBirinci Sayiyi giriniz... : ");
        int s2 = sayiOku(oku, "\nIkinci Sayiyi giriniz.. : ");
        int s3 = sayiOku(oku, "\nUcuncu sayiyi giriniz... : ");

        sonucYazdir(siralaUcSayi(s1, s2, s3));
    }
}