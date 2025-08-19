import java.util.Scanner;

public class EvenOddCount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter number of elements: ");
        int size = scanner.nextInt();
        int[] array = new int[size];
     
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            array[i] = scanner.nextInt();
        }
        
        int evenCount = 0, oddCount = 0;
        for (int num : array) {
            if (num % 2 == 0) evenCount++;
            else oddCount++;
        }
         
        System.out.println("Even numbers: " + evenCount);
        System.out.println("Odd numbers: " + oddCount);
        
        scanner.close();
    }
}

