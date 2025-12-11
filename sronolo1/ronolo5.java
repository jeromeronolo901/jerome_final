
/**
 * Write a description of class ronolo5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ronolo5
{
    public static void main (String [] args) {
        
        int [] nums = {10, 20, 35, 40, 50};
        
        int search = 36;
        
        for (int j = 0; j < nums.length; j++) {
            if (nums[j] == search) {
                System.out.println(search + "found at index " + j);
                break;
            }
        }
    }
}