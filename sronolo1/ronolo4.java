
/**
 * Write a description of class ronolo4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ronolo4
{
     public static void main (String [] args) {
        
        int [] nums = {5, 12, 3, 9, 25};
        
        int smallest = nums[0];
        int largest = nums[0];
        
        for (int j = 1; j < nums.length; j++)
        {
            if (nums[j] < smallest) {
                smallest = nums[j];
            }
            if(nums[j] > largest) {
                largest = nums[j];
            }
        }
        System.out.println("Smallest number: " + smallest);
        
        System.out.println("Largest number: " + largest);
    }
}