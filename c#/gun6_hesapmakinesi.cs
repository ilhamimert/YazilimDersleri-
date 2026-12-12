internal class Program
{
    private static void Main(string[] args)
    {
        int secim;

        do
        {
            Console.WriteLine("\n1 - Toplama");
            Console.WriteLine("2 - Çikartma");
            Console.WriteLine("3 - Çarpma");
            Console.WriteLine("4 - Bölme");
            Console.WriteLine("5 - Moda Alma");
            Console.WriteLine("6 - Üssünü Alma");
            Console.WriteLine("0 - Çikiş");
            Console.Write("Seçiminiz..: ");
            secim = Convert.ToInt32(Console.ReadLine());

            if (secim >= 1 && secim <= 6)
            {
                Console.Write("Birinci Sayiyi Giriniz..: ");
                double a = Convert.ToDouble(Console.ReadLine());
                Console.Write("İkinci Sayiyi Giriniz..: ");
                double b = Convert.ToDouble(Console.ReadLine());

                switch (secim)
                {
                    case 1: Console.WriteLine("Sonuç : " + (a + b)); break;
                    case 2: Console.WriteLine("Sonuç : " + (a - b)); break;
                    case 3: Console.WriteLine("Sonuç : " + (a * b)); break;
                    case 4:
                        if (b == 0)
                        {
                            Console.WriteLine("Sifira bölünemez!");
                        }
                        else
                        {
                            Console.WriteLine("Sonuç : " + (a / b));
                        }
                        break;
                    case 5:
                        if (b == 0)
                        {
                            Console.WriteLine("Sifira bölünemez!");
                        }
                        else
                        {
                            Console.WriteLine("Sonuç : " + (a % b));
                        }
                        break;
                    case 6:
                        double us = 1;
                        for (int i = 0; i < b; i++)
                        {
                            us *= a;
                        }
                        Console.WriteLine("Sonuç : " + us);
                        break;
                }
            }
            else if (secim != 0)
            {
                Console.WriteLine("Geçersiz seçim!");
            }
        } while (secim != 0);
    }
}
