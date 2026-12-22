// SORU: Verilen dizideki pozitif sayilari ve negatif sayilari ayri metotlarla (pozitifYazdir, negatifYazdir) listeleyin.
public class Ders18
{
    public static void pozitifYazdir(int[]dizi)
    {
        for (int i = 0; i < dizi.length; i++)
        {
            if (dizi[i] > 0)
            {
                System.out.println("\t" + dizi[i]);
            }
        }
    }
    public static void negatifYazdir(int[]dizi)
    {
        for (int i = 0; i < dizi.length; i++)
        {
            if (dizi[i] < 0)
            {
                System.out.println("\t" + dizi[i]);
            }
        }
    }
    public static void main(String[] args)
    {
        int [] dizi = {3,-9,0,7,-2,75,0,-98};
        
        System.out.println("\nPozitif sayilar : ");
        System.out.println("\n-------------------------------------\n");
        pozitifYazdir(dizi);

        System.out.println("\nNegatif sayilar : ");
        System.out.println("\n-------------------------------------\n");
        negatifYazdir(dizi);
    }
}
