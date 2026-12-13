package SET3;

public class MatrixMultiplication {
    public static void main(String[] args) {

        int a[][] = {
            {1, 2},
            {3, 4}
        };

        int b[][] = {
            {5, 6},
            {7, 8}
        };

        int res[][] = new int[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {

                for (int k = 0; k < 2; k++) {
                    res[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(res[i][j] + " ");
            }
            System.out.println();
        }
    }
}