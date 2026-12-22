// SORU: Verilen dizideki pozitif, negatif ve sifir sayilarinin adedini bir metot (sayiSay) ile hesaplayip yazdirin.
public class Ders17
{
    public static void sayiSay(int[] dizi)
    {
        int pozitif = 0;
        int negatif = 0;
        int sifir = 0;

        for (int i = 0; i < dizi.length; i++)
        {
            if (dizi[i] > 0)
            {
                pozitif++;
            }
            else if (dizi[i] < 0)
            {
                negatif++;
            }
            else
            {
                sifir++;
            }
        }

        System.out.println("Pozitif sayi adedi : " + pozitif);
        System.out.println("Negatif sayi adedi : " + negatif);
        System.out.println("Sifir sayi adedi : " + sifir);
    }

    public static void main(String[] args)
    {
        int [] dizi = {3,-9,0,7,-2,75,0,-98};
        sayiSay(dizi);
    }
}
