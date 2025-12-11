
/**
 * Write a description of class ronolo10 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ronolo10
{
     public static void main (String [] args) {
       
       int [] Roms = {3, 7, 8, 9, 10, 13};
       int index = -1;
       
       for (int j = 0; j < Roms.length; j++) {
           if (Roms[j] % 2 == 0) {
               index = j;
               break;
           }
       }
       
       if (index != -1) {
           System.out.println("The first even number is at index: " + index);
       } else {
           System.out.println("No even number found in the array.");
       }
   }
}