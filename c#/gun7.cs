using System;

namespace ConsoleApp10
{
    internal class Program
    {
        static void Main(string[] args)
        {
            int sayi, sonuc = 1;
            Console.Write("\nBir Sayi Giriniz...: ");
            sayi = Convert.ToInt32(Console.ReadLine());
            for (int i = 1; i <= sayi; i++)
            {
                sonuc *= i;
            }
            Console.Write("\n" + sayi + "! = ");
            if (sayi < 1)
            {
                Console.Write("1");
            }
            for (int i = sayi; i >= 1; i--)
            {
                Console.Write(i);
                if (i > 1)
                {
                    Console.Write(" x ");
                }
            }
            Console.Write(" = " + sonuc);
        }
    }
}
