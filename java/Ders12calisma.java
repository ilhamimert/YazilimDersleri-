// SORU: Tek sayilardan (1-19) olusan 10 elemanli bir dizi tanimlayin ve for dongusuyle elemanlarini yazdirin.
public class Ders12calisma
{
    public static void main(String[] args)
    {
      int [] deneme = new int[]{1,3,5,7,9,11,13,15,17,19};
      for(int i=0;i<deneme.length;i++)
      {
        System.out.print(deneme[i]+" ");
      }
    }
}

