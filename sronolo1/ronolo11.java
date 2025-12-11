
/**
 * Write a description of class ronolo11 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ronolo11
{
    public static void main (String [] args) {
        
        int[] Roms = {10, 21, 32, 50, 47};

        System.out.println("Even numbers and their indexes:");

        for (int j = 0; j < Roms.length; j++) {
            if (Roms[j] % 2 == 0) {  
                System.out.println(Roms[j] + " is even at index " + j);
            }
        }
    }
}