
/**
 * Write a description of class roinolo1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class roinolo1
{
   public static void main (String [] args) {
        Scanner j = new Scanner(System.in);
        int number = 0;
        
        while (number < 1 || number > 100) {
            System.out.print("Enter a number between 1 and 100: ");
            if (j.hasNextInt()) {
                number = j.nextInt();
                if (number < 1 || number > 100) {
                    System.out.println("Number out of reach try again.");
                }
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                j.next();
            }
        }
        
        System.out.println("You entered a valid number: " + number);
    }
}