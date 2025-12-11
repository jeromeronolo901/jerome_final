
/**
 * Write a description of class ronolo18 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ronolo18
{
    public static void main (String [] args) {
        
        int[] Roms = {10, 20, 30, 10, 50}; 
        
        boolean hasDuplicate = false; 

        for (int j = 0; j < Roms.length; j++) {
            for (int r = j + 1; r < Roms.length; r++) {
                if (Roms[j] == Roms[r]) {
                    hasDuplicate = true;
                    break; 
                }
            }
            if (hasDuplicate) {
                break; 
            }
        }

        if (hasDuplicate) {
            System.out.println("The array contains duplicated values.");
        } else {
            System.out.println("No duplicates found in the array.");
        }
    }
}