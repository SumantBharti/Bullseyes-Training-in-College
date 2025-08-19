public class CheckspareseMatrix {
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 0, 0},
            {0, 0, 1},
            {0, 1, 0}
        };
        int zeroCount = 0, nonZeroCount = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == 0) {
                    zeroCount++;
                } else {
                    nonZeroCount++;
                }
            }
        }
        if (zeroCount > nonZeroCount) {
            System.out.println("The given matrix is a sparse matrix.");
        } else {
            System.out.println("The given matrix is not a sparse matrix.");
        }
    }
}
