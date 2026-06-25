import java.util.Arrays;

public class Lab6 {
    static int N = 4;
    static int M = 5;
    static int[][] A = new int[N][M];
    static int[][] J = new int[N][M];

    public static void main(String[] args) {
        getMatrixA();
        getMatrixJ();

        System.out.println("A:" + Arrays.deepToString(A));
        System.out.println("J: " + Arrays.deepToString(J));
    }

    static int[][] getMatrixA() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                A[i][j] = 19 * (i + 1);
            }
        }

        return A;
    }

    static int[][] getMatrixJ() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                J[i][j] = ((i + 1) * (j + 1)) - 1;
            }
        }

        return J;
    }
}