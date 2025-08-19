public class Lowertringlematrix {
    public static void main(String[] args) {
        int[][] array = {
            {1, 0, 0},
            {4, 5, 0},
            {7, 8, 9}
        };

        System.out.println("Elements of the lower triangular matrix:");
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (i >= j) {
                    System.out.print(array[i][j] + " ");
                } else {
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }
}
