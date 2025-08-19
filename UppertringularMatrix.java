public class UppertringularMatrix {
    public static void main(String[] args) {
        int[][] array = {
            {1, 2, 3},
            {0, 5, 6},
            {0, 0, 9}
        };

        System.out.println("Elements of the upper triangular matrix:");
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (i <= j) {
                    System.out.print(array[i][j] + " ");
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }
}
