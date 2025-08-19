
public class Array Example {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
      
        System.out.print("Enter number of elements: ");
        int size = scanner.nextInt();
        int[] array = new int[size];
      
        for (int i = 0; i < size; i++) {
            array[i] = scanner.nextInt();
        }
     
        for (int num : array) {
            System.out.println(num);
        }
        
        scanner.close();
    }
}


