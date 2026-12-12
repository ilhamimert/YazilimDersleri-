using System;

class Program
{
    static void Main()
    {
        int satir = 3;
        int sutun = 4;
        int[,] dizi = new int[satir, sutun];

        Random rnd = new Random();
        for (int i = 0; i < satir; i++)
        {
            for (int j = 0; j < sutun; j++)
            {
                dizi[i, j] = rnd.Next(1, 101);
            }
        }
        for (int i = 0; i < satir; i++)
        {
            for (int a = 0; a < sutun - 1; a++)
            {
                for (int b = 0; b < sutun - 1 - a; b++)
                {
                    if (dizi[i, b] < dizi[i, b + 1])
                    {
                        int gecici = dizi[i, b];
                        dizi[i, b] = dizi[i, b + 1]; 
                        dizi[i, b + 1] = gecici;
                    }
                }
            }
        }
        for (int i = 0; i < satir; i++)
        {
            for (int j = 0; j < sutun; j++)
            {
                Console.Write(dizi[i, j] + "\t");
            }
            Console.WriteLine();
        }
    }
}

// iki boyutlu dizide rastgele sayi olusturuyor iste 