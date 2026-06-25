import java.util.Arrays;

public class Lab7 {
    static double[][] matrix = {
            {2, 5, 0, 6, 1, -15},
            {-10, 8, 7, 2, 6, 4},
            {-6, 2, 0, 6, 8, 0},
            {-2, 6, 7, 9, 3, -9}
    };

    public static void main(String[] args) {
        System.out.println(countRowsWithoutZero(matrix));
        System.out.println(Arrays.toString(sumOfMinMaxInEachRow(matrix)));
    }

    static int countRowsWithoutZero(double[][] matrix) {
        int count = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 6; j++) {
                if (matrix[i][j] == 0) {
                    count = count + 1;
                    break;
                }
            }
        }

        return count;
    }

    static double[] sumOfMinMaxInEachRow(double[][] matrix) {

        double[] sumEl = new double[4];

        for (int i = 0; i < 4; i++) {
            double min = matrix[i][0];
            double max = matrix[i][0];

            for (int j = 0; j < 6; j++) {
                if (matrix[i][j] < min) {
                    min = matrix[i][j];
                }
                else if (matrix[i][j] > max) {
                    max = matrix[i][j];
                }
            }
            sumEl[i] = min + max;
        }

        return sumEl;
    }
}