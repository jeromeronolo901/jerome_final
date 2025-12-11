
/**
 * Write a description of class ronolo6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ronolo6
{
    public static void main (String [] args) {
        
        int Roms[] = {10, 13, 5, 22, 7, 30, 9};
        
        int sum = 0;
        int count = 0;
        
        for (int j = 0; j < Roms.length; j++) {
            
            if (Roms[j] % 2 !=0) {
                sum += Roms[j];
                count++;
            }
        }
        
        if (count > 0) {
            double average = (double) sum / count;
            System.out.println("Average for odd numbers = " + average);
        } else {
            System.out.println("No odd numbers found! ");
        }
    }
}