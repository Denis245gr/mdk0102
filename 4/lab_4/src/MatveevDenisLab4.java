import java.util.Arrays;

public class MatveevDenisLab4 {
    static int[] s = {12, 2, 5, -12, 4, 7, 3, 7, 4, 2, 9, 6, -4, -5, 6};

    static int getProizv() {
        int z = 13;
        int proizv = 1;

        for (int i = 0; i < s.length; i++)
            if (s[i] > z)
                proizv = proizv * s[i];

        return proizv;
    }

    static double[] getMassiv() {
        double[] n = new double[15];
        for (int i = 0; i < n.length; i++) {
            n[i] = (s[i] / 3.0) - 6;
        }

        return n;
    }
}