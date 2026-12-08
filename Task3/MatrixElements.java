package Task3;

public class MatrixElements {
    public static void main(String[] args) {
        int n = 3;
        int[][] matrix = new int[n][n];

        int value = 1;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = value++;
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }

            System.out.println();
        }
    }
}