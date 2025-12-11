
/**
 * Write a description of class ronolo13 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ronolo13
{
    public static void main (String [] args) {
        
        int[] grades = {80, 65, 90, 70, 76, 50, 88};

        int passed = 0;
        int failed = 0;

        for (int j = 0; j < grades.length; j++) {
            if (grades[j] > 75) {
                passed++;
            } else if (grades[j] < 75) {
                failed++;
            }
        }

        System.out.println("Number of students who passed: " + passed);
        System.out.println("Number of students who failed: " + failed);
    }
}