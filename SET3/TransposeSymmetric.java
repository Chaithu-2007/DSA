package SET3;

public class TransposeSymmetric {
    public static void main(String[] args) {

        int a[][] = {
            {1, 2},
            {2, 1}
        };

        int trans[][] = new int[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                trans[j][i] = a[i][j];
            }
        }

        System.out.println("Transpose:");

        boolean symmetric = true;

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {

                System.out.print(trans[i][j] + " ");

                if (a[i][j] != trans[i][j]) {
                    symmetric = false;
                }
            }
            System.out.println();
        }

        if (symmetric)
            System.out.println("Symmetric: Yes");
        else
            System.out.println("Symmetric: No");
    }
}