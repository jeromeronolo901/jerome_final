
/**
 * Write a description of class ronolo9 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class ronolo9
{
    public static void main (String [] args) {
        
        Scanner Roms = new Scanner(System.in);
        int sum = 0;
        int number;
        
        do {
            System.out.print("Enter a number (0 to stop): ");
            number = Roms.nextInt();
            sum += number;
        } while (number != 0);
        
        System.out.println("The total sum is: " + sum);
        Roms.close();
    }
}