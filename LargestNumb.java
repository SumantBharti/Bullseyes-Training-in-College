import java.util.Scanner;

public class LargestNumb {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int max = Integer.MIN_VALUE;

        for (int i = scanner.nextInt(); i > 0; i--) {
            max = Math.max(max, scanner.nextInt());
        }

        System.out.println(max);
        scanner.close();
    }
}
