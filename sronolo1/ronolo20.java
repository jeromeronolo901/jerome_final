
/**
 * Write a description of class ronolo20 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ronolo20
{
   public static void main (String [] args) {
        
        int[] Roms = {10, 25, 30, 42, 19, 50, 7};

        System.out.print("Even numbers greater than 20: ");
        for (int j = 0; j < Roms.length; j++) {
            if (Roms[j] > 20 && Roms[j] % 2 == 0) {
                System.out.print(Roms[j] + " ");
            }
        }
    }
}