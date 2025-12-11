
/**
 * Write a description of class ronolo19 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ronolo19
{
     public static void main (String [] args) {
       
       String[] students = {"Alice", "Bob", "Charlie", "David", "Eva"};

        int[] grades = {85, 90, 78, 92, 88};

        System.out.println("Student Grades:");
        for (int j = 0; j < students.length; j++) {
            System.out.println(students[j] + ": " + grades[j]);
        }
   }
}