public class Polynomial {
    public static void main(String[] args) {
        int x = 2; // Input value for x
        int n = 4; // Degree of the polynomial (n)

        // Call the recursive function
        int result = polynomial(x, n);
        
        // Print the result
        System.out.println("Polynomial value: " + result);
    }

    // Recursive function to evaluate the polynomial
    public static int polynomial(int x, int n) {
        if (n == 0) {
            return 1;  // Base case: x^0 = 1
        } else {
            return (int) Math.pow(x, n) + polynomial(x, n - 1);  // x^n + P(x, n-1)
        }
    }
}
