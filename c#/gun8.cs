using System;

namespace ConsoleApp11
{
    internal class Program
    {
        static void Main(string[] args)
        {
            int sayi;
            Console.Write("\nBir Sayi Giriniz.. : ");
            sayi = Convert.ToInt32(Console.ReadLine());
            for (int i = 0; i < sayi; i++)
            {
                for (int j = 0; j < sayi; j++)
                {
                    Console.Write("*");
                }
                Console.WriteLine();
            }
        }
    }
}
