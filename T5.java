/*
    Nama: Farel Jovander Afdillah 
    NIM: 2501083017
    Program: KELIPATAN 3 DAN 4
 */

/**
 *
 * @author Kaizen_Farel
 */
import java.util.Scanner;
public class T5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); 
        int awal = input.nextInt();
        int akhir = input.nextInt();
        for (int i = awal; i <= akhir; i++) 
        { 
            if (i % 3 == 0 && i % 4 == 0) { 
                System.out.print(i + " "); 
            } 
        } 
    }
}
