public class RotationArray {
    public static void main(String[] args) {
        int[] arr = {1, 1, 3, 4, 5};
        int n = 3; 
        int temp;

        for (int i = 0; i < n; i++) {
            int j, last;

          
            last = arr[arr.length - 1];

            for (j = arr.length - 1; j > 0; j--) {
               
                arr[j] = arr[j - 1];
            }

            arr[0] = last;
        }

       
        System.out.println("Array after left rotation: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
