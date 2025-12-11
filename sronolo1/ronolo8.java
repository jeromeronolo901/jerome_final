
/**
 * Write a description of class ronolo8 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ronolo8
{
    public static void main(String [] args) {
        
        int[] A = {5, 10, 15, 20, 25};
        int[] B = new int[A.length];  

        
        for (int j = 0; j < A.length; j++) {
            B[j] = A[j];
        }

        
        System.out.println("Array A:");
        for (int j = 0; j < A.length; j++) {
            System.out.print(A[j] + " ");
        }

        
        System.out.println("\n\nArray B (copied values):");
        for (int j = 0; j < B.length; j++) {
            System.out.print(B[j] + " ");
        }
    }
}