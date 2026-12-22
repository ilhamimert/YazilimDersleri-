// SORU: a degiskeninin 10'dan buyuk, kucuk veya esit oldugunu if-else if-else ile kontrol edip sonucu yazdirin.
public class Ders2
{
    public static void main(String[] args)
    {
        int a=10;
        if(a>10)
        {
            System.out.println("A sayisi 10 dan buyuktur");
        }
        else if (a<10)
        {
            System.out.println("A sayisi 10 dan kucuktur");
        }
        else
        {
            System.out.println("A sayisi 10 a esittir");
        }
    }
}