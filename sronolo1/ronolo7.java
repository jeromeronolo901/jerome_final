
/**
 * Write a description of class ronolo7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ronolo7
{
    public static void main(String [] args) {
        
        int [] Roms = {-5, 10, -3, 7, -20, 15};
        
        System.out.println("Original values: ");
        
        for (int j = 0; j < Roms.length; j++) {
            System.out.print(Roms[j] + " ");
        }
        
        System.out.println("\n\nConverting negative to positive...");
         
        for (int j = 0; j < Roms.length; j++) {
            if (Roms[j] < 0) {
                Roms[j] = -Roms[j];
            }
        }
        
        System.out.println("\nNew values: ");
        for (int j = 0; j < Roms.length; j++) {
            System.out.print(Roms[j] + " ");
        }
    }
}