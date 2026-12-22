// SORU: Kullanicidan bir tam sayi alin. Sayinin tek mi cift mi oldugunu, ayrica pozitif, negatif veya sifir olup olmadigini ekrana yazdirin.
import java.util.Scanner;

public class sinav {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Bir tam sayi giriniz: ");
        int sayi = sc.nextInt();

        if (sayi % 2 == 0) {
            System.out.println("Sayi cifttir.");
         } else
          {
            System.out.println("Sayi tektir.");
              }

             if (sayi > 0) {
         System.out.println("Sayi pozitiftir.");
        } else if (sayi < 0) {
            System.out.println("Sayi negatiftir.");
             }
              else 
             {
            System.out.println("Sayi sifirdir.");
        }
    }
}
 