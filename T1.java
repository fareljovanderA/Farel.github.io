/*
    Nama: Farel Jovander Afdillah 
    NIM: 2501083017
    Program: Menghitung pendapatan Dina
 */
/**
 *
 * @author Kaizen_Farel
 */
import java.util.Scanner;
public class T1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
    int totalHalaman = 50;
    int hargaPerHalaman = 15000;
    System.out.print("Masukkan jumlah halaman yang sudah diketik: ");
    int x = input.nextInt();
    int uangDiterima = x * hargaPerHalaman;
    int sisaHalaman = totalHalaman - x;
    int uangMaksimal = totalHalaman * hargaPerHalaman;
    System.out.println("Uang yang sudah diterima: Rp " + uangDiterima);
    System.out.println("Sisa halaman: " + sisaHalaman);
    System.out.println("Total uang jika selesai: Rp " + uangMaksimal); }
}
