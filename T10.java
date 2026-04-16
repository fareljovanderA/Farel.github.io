/*
    Nama: Farel Jovander Afdillah 
    NIM: 2501083017
    Program: TIKET BUS
 */
/**
 *
 * @author Kaizen_Farel
 */
import java.util.Scanner;
public class T10 {
   public static void main(String[] args) { 
       Scanner input = new Scanner(System.in);
    // Input dari user 
   System.out.println("=== PROGRAM TIKET BUS ===");
   System.out.print("Masukkan tujuan (Surabaya/Yogya): ");
   String tujuan = input.nextLine();
   System.out.print("Masukkan kelas (Eksekutif/Ekonomi): ");
   String kelas = input.nextLine();
   System.out.print("Masukkan jumlah tiket: ");
   int jumlah = input.nextInt();
   int harga = 0; 
// Menentukan harga
   if (tujuan.equalsIgnoreCase("Surabaya") && kelas.equalsIgnoreCase("Eksekutif")) { 
       harga = 200000; 
   } else if (tujuan.equalsIgnoreCase("Yogya") && kelas.equalsIgnoreCase("Ekonomi")) {
       harga = 100000;
   } else { System.out.println("Data tidak tersedia!");
   return;
} 
   double total = harga * jumlah;
   double diskon = 0; 
// Diskon 
if ((tujuan.equalsIgnoreCase("Surabaya") && kelas.equalsIgnoreCase("Eksekutif") ||
        tujuan.equalsIgnoreCase("Yogya") && kelas.equalsIgnoreCase("Ekonomi")) && jumlah >= 4) 
{
    diskon = total * 0.1;
} 
double bayar = total - diskon; 
// Output
System.out.println("\n=== HASIL ===");
System.out.println("Harga per tiket : " + harga); System.out.println("Total harga : " + total);
System.out.println("Diskon : " + diskon); 
System.out.println("Total bayar : " + bayar);
}
}
