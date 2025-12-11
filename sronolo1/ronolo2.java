
/**
 * Write a description of class ronolo2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ronolo2
{
     public static void main (String [] args) {
        int [] numbers = {1, 7, 3, 7, 4, 7, 8, 7, 5, 7,};
        
        int count = 0;
        
        for (int j = 0; j < numbers.length; j++) {
            if (numbers [j] == 7) {
                count++;
            }
        }
        System.out.println("The number 7 appears " + count + " times.");
    }
}