import java.util.Scanner;

public class GreaterElement{
    public static void main(String[] args) {
        // Create a scanner object for input
        Scanner scanner = new Scanner(System.in);
        
        // Read the size of the array
        int N = scanner.nextInt();
        
        // Initialize the array
        int[] Arr = new int[N];
        
        // Read the elements of the array
        for (int i = 0; i < N; i++) {
            Arr[i] = scanner.nextInt();
        }
        
        // Variable to count the number of elements greater than all prior elements
        int count = 0;
        
        // Variable to keep track of the maximum element encountered so far
        int maxSoFar = Integer.MIN_VALUE;
        
        // Loop through the array to count elements greater than all prior elements
        for (int i = 0; i < N; i++) {
            // If current element is greater than maxSoFar, it should be counted
            if (Arr[i] > maxSoFar) {
                count++;
                maxSoFar = Arr[i];  // Update maxSoFar to current element
            }
        }
        
        // Output the result
        System.out.println(count);
        
        // Close the scanner object
        scanner.close();
    }
}