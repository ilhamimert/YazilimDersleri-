// SORU: Kullanicidan eleman sayisini alin, o boyutta bir dizi olusturup elemanlari kullanicidan girin ve diziyi ekrana yazdirin.
import java.util.Scanner; 

public class Ders13 {
    public static void main(String[] args) {
        Scanner oku = new Scanner(System.in);

        System.out.print("Eleman sayinizi giriniz: ");
        int sayi = oku.nextInt();

        int[] dizi = new int[sayi];

        // Diziye eleman alma
        for (int i = 0; i < dizi.length; i++) {
            System.out.print((i + 1) + ". elemani giriniz: ");
            dizi[i] = oku.nextInt();
        }

        for (int i = 0; i < dizi.length; i++) {
            System.out.print(dizi[i] + " ");
        }

        oku.close(); 
    }
}

