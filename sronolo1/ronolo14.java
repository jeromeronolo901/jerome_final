
/**
 * Write a description of class ronolo14 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ronolo14
{
    public static void main (String [] args) {
        
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.print("Original array: ");
        for (int j = 0; j < numbers.length; j++) {
            System.out.print(numbers[j] + " ");
        }

        System.out.println();

        System.out.print("\nReversed array: ");
        for (int j = numbers.length - 1; j >= 0; j--) {
            System.out.print(numbers[j] + " ");
        }
    }
}