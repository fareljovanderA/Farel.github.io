/*
    Nama: Farel Jovander Afdillah 
    NIM: 2501083017
    Program: DIES / DEKADE
 */

/**
 *
 * @author Kaizen_Farel
 */
import java.util.Scanner;
public class T6 {
    public static void main(String[] args) { 
        Scanner input = new Scanner(System.in);
        int umur = input.nextInt();
        if (umur % 10 == 0)
        {
            System.out.println("Dekade ke " + (umur / 10));
        } else { 
            System.out.println("Dies Natalis ke " + umur);
        } 
    }
}
