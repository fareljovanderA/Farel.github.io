/*
    Nama: Farel Jovander Afdillah 
    NIM: 2501083017
    Program: POLA ANGKA
 */

/**
 *
 * @author Kaizen_Farel
 */
import java.util.Scanner;
public class T9 {
    public static void main(String[] args) { 
        Scanner input = new Scanner(System.in);
        
        int n = input.nextInt();
        
        for (int i = n; i >= 1; i--) { 
            for (int j = 1; j < i; j++) {
                System.out.print("  "); 
            } 
            for (int k = i; k <= n; k++) {
                System.out.print(k +" ");
            }
            System.out.println(); 
        } 
    }
}
