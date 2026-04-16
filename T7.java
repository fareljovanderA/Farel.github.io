/*
    Nama: Farel Jovander Afdillah 
    NIM: 2501083017
    Program: LEMBUR
 */

/**
 *
 * @author Kaizen_Farel
 */
import java.util.Scanner;
public class T7 {
    public static void main(String[] args) { 
        Scanner input = new Scanner(System.in);
        int jam = input.nextInt();
        if (jam > 50) jam = 50;
        int upah;
        if (jam <= 20) {
            upah = jam * 2000;
        } else {
            upah = jam * 3000;
        } System.out.println("Total upah: " + upah);
    }
}
