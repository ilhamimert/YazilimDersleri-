// SORU: Dizideki pozitif veya negatif sayilari, karakter parametresine (p/n) gore tek bir metotla (P_N_yazdir) yazdirin; gecersiz secimde uyari verin.
public class Ders19 {
    public static void P_N_yazdir(int[] dizi, char tur) {
        if (tur == 'p') {
            for (int i = 0; i < dizi.length; i++) {
                if (dizi[i] > 0) {
                    System.out.print("\n" + dizi[i]);
                }
            }
        } else if (tur == 'n') {
            for (int i = 0; i < dizi.length; i++) {
                if (dizi[i] < 0) {
                    System.out.print("\n" + dizi[i]);
                }
            }
        } else {
            System.out.print("\nDogru tur secimi yapiniz (pozitif(p) - negatif(n))");
        }
    }

    public static void main(String[] args) {
        int[] sayilar = { 1, 2, 3, -1, -2, -4, 0, 0 };
        char tmp = 'p';
        System.out.print("\nDizideki Pozitif Sayilar.....");
        System.out.print("\n-----------------------------");
        P_N_yazdir(sayilar, tmp);
        tmp = 'n';
        System.out.print("\nDizideki negatif Sayilar.....");
        System.out.print("\n-----------------------------");
        P_N_yazdir(sayilar, tmp);

    }

}
