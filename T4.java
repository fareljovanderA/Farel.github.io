/*
    Nama: Farel Jovander Afdillah 
    NIM: 2501083017
    Program: Input Genap
 */

/**
 *
 * @author Kaizen_Farel
 */
import java.util.Scanner;
public class T4 {
    public static void main(String[] args) { 
        Scanner input = new Scanner(System.in);
        int angka;
        do { 
            System.out.print("Masukkan bilangan genap: ");
            angka = input.nextInt();
        } while (angka % 2 != 0);
        
        System.out.println("Hasil: " + (angka + 1)); 
    }
}
