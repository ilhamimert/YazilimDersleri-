int gun = 7; // gun değişkeni oluşturuluyor, başlangıç değeri 7 (aşağıda kullanıcı girişiyle zaten değişecek)
Console.WriteLine("Haftanın Kaçıncı Günü"); // Kullanıcıya soruyu sorar
gun = Convert.ToInt16(Console.ReadLine()); // Klavyeden yazılan metni okuyup küçük tam sayıya (Int16) çevirir ve gun'e atar
// Not: sayı olmayan bir şey yazılırsa program FormatException ile çöker
switch (gun) // gun'ün değerine göre uygun case'e atlar
{
    case 1: Console.WriteLine("pazartesi"); break; 
    case 2: Console.WriteLine("sali"); break; 
    case 3: Console.WriteLine("çarsamba"); break; 
    case 4: Console.WriteLine("perşembe"); break; 
    case 5: Console.WriteLine("cuma"); break; 
    case 6: Console.WriteLine("cumartesi"); break; 
    case 7: Console.WriteLine("pazar"); break; 
    default: Console.WriteLine("Hiç Biri Çalışmadı Hatalı Gün Tekrar Deneyiniz"); break; // 1-7 dışında bir sayı girilirse hata mesajı verir
    
}

// GENEL ÖZET (gun3): Kullanıcıdan 1-7 arası sayı alır ve switch-case ile haftanın hangi günü olduğunu yazar.
