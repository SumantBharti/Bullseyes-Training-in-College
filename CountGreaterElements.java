import java.util.Scanner;

public class CountGreaterElements {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input size of the array
        int N = scanner.nextInt();
        int[] Arr = new int[N];

        // Input array elements
        for (int i = 0; i < N; i++) {
            Arr[i] = scanner.nextInt();
        }

        // Initialize count and maxSoFar
        int count = 1; // First element is always counted
        int maxSoFar = Arr[0];

        // Iterate through the array
        for (int i = 1; i < N; i++) {
            if (Arr[i] > maxSoFar) {
                count++;
                maxSoFar = Arr[i];
            }
        }

        // Output the result
        System.out.println(count);

        scanner.close();
    }
}