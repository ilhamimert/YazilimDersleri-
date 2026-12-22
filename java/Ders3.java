// SORU: Boy (cm) ve kilo (kg) bilgisinden vucut kitle indeksini hesaplayin; indekse gore Zayif, Normal, Fazla kilolu veya Obez durumunu yazdirin.
public class Ders3
{
    public static void main(String[] args)
    {
        int boyCm=196;
        double kilo=100.07;

        double boyMetre=boyCm/100.0;// boyu cm olarak aliyoruz metreye cevirmek icin 100 e boluyoruz 
        double indeks=kilo/(boyMetre*boyMetre);// burasi hesaplama kismi double ondalikli oldugundan kullandik karesini birbiriyle carparak aldik 

        System.out.println("Boy: "+boyCm+" cm");
        System.out.println("Kilo: "+kilo+" kg");// yanindaki degerler x + abc + y yapiyor yani mesela  x+cikan deger+y
        System.out.println("Boy kutle indeksi: "+indeks);

        if(indeks<18.5)
        {
            System.out.println("Durum: Zayif");
        }
        else if(indeks<25)
        {
            System.out.println("Durum: Normal");
        }
        else if(indeks<30)
        {
            System.out.println("Durum: Fazla kilolu");
        }
        else
        {
            System.out.println("Durum: Obez");
        }
    }
}
