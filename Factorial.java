public class Factorial {
    public static void main(String[] args) {
        int number = 10; // Change this to the desired number
        long factorial = 1;
        int i = 1;

        // Calculate factorial using a while loop
        while (i <= number) {
            factorial *= i;
            i++;
        }
 
        // Output the result
        System.out.println("Factorial of " + number + " is: " + factorial);
    }
}
