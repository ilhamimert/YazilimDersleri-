Console.Write("Kaç tane Fibonacci sayisi yazilsin: ");
int adet = Convert.ToInt32(Console.ReadLine());
int onceki = 0;
int simdiki = 1;
Console.WriteLine("\nFibonacci serisi:");
for (int i = 0; i < adet; i++)
{
    Console.Write(onceki + " ");
        int sonraki = onceki + simdiki;
        onceki = simdiki;
    simdiki = sonraki;
}
Console.WriteLine();
