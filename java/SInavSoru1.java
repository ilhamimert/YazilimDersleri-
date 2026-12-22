// SORU: Kullanicidan 3 tane sayi alin. Bu sayilari en buyuk, ortanca ve en kucuk olarak ekrana yazdirin.
import java.util.Scanner;

public class SInavSoru1 {

    public static void main(String[] args)
    {
        Scanner oku = new Scanner(System.in);
        int s1,s2,s3;
        System.out.print("\nBirinci Sayiyi giriniz... : ");
        s1=oku.nextInt();
        System.out.print("\nIkinci Sayiyi giriniz.. : ");
        s2=oku.nextInt();
        System.out.print("\nUcuncu sayiyi giriniz... : ");
        s3=oku.nextInt();
        int enb=0,enk=0,ort=0;
        if(s1>s2 && s1>s3)
        {
            enb=s1;
            if(s2>s3)
            {
                ort=s2;
                enk=s3;
            }else
            {
                ort=s3;
                enk=s2;
            }
        }
        else if(s2>s1 && s2>s3)
        {
            enb=s2;
            if(s1>s3)
            {
                ort=s1;
                enk=s3;
            }else
            {
                ort=s3;
                enk=s1;
            }
        }
        else
        {
            enb=s3;
            if(s1>s2)
            {
                ort=s1;
                enk=s2;
            }else
            {
                ort=s2;
                enk=s1;
            }
        }
        System.out.println("\nEn buyuk : " + enb);
        System.out.println("Ortanca  : " + ort);
        System.out.println("En kucuk : " + enk);
    }
}
