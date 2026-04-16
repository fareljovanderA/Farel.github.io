/*
    Nama: Farel Jovander Afdillah 
    NIM: 2501083017
    Program: Kelipatan 11 Gaji
 */

/**
 *
 * @author Kaizen_Farel
 */
import java.util.Scanner;
public class T3 {
    public static void main(String[] args){ 
        Scanner input = new Scanner(System.in);
    int awal = input.nextInt();
    int akhir = input.nextInt();
    int jumlah = 0, count = 0;
    for (int i = awal; i <= akhir; i++)
    {
        if (i % 11 == 0 && i % 2 != 0)
        {
            System.out.print(i + " ");
            jumlah += i;
            count++;
        } 
    } 
    System.out.println("\nJumlah: " + jumlah);
    System.out.println("Rata-rata: " + (jumlah / count));
    }
}
