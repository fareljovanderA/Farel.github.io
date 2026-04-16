/*
    Nama: Farel Jovander Afdillah 
    NIM: 2501083017
    Program: Diskon SUSU
 */
/**
 *
 * @author Kaizen_Farel
 */
import java.util.Scanner;
public class T2 {
    public static void main(String[] args) { 
        Scanner input = new Scanner(System.in);
    System.out.print("Merek (X/Y/Z): ");
    String merk = input.next(); System.out.print("Jumlah: ");
    int jumlah = input.nextInt(); int harga = 0;
    double diskon = 0; if (merk.equals("X")) { harga = 40000;
    if (jumlah >= 3) diskon = 0.1;
    } else if (merk.equals("Y")) { harga = 50000;
    if (jumlah > 3) diskon = 0.12;
    } else if (merk.equals("Z")) { harga = 60000;
    diskon = 0.15; } double total = harga * jumlah;
    double potongan = total * diskon;
    double bayar = total - potongan;
    System.out.println("Total: " + total);
    System.out.println("Diskon: " + potongan);
    System.out.println("Bayar: " + bayar); }
}
