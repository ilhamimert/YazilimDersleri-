// SORU: Karsilastirma operatorlerini (<, >, <=, >=, ==, !=) ve artirma/azaltma operatorlerinin (b++, ++b, b--, --b) calismasini gosteren bir program yazin.
public class Ders1
{
    public static void main(String[] args)
    {
       
        int a=5,b=10;
        int c=10;
        b=c/a;
        System.out.println(a<b);
         System.out.println(a>b);
          System.out.println(a<=b);
           System.out.println(a>=b);
            System.out.println(a==b);
             System.out.println(a!=b);
              System.out.println(".............");
               System.out.println(b);
                System.out.println(b++);
                 System.out.println(b);
                  System.out.println(++b);
                   System.out.println(b);
                    System.out.println(b--);
                     System.out.println(b);
                      System.out.println(--b);
                       System.out.println(b);
                       


    }
}