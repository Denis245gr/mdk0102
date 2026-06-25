import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MatveevDenisLab4Test {

    @Test
    void testGetProizv() {
        int expected = 1;
        int actual = MatveevDenisLab4.getProizv();

        assertEquals(expected, actual);
    }

    @Test
    void testGetMassiv() {
        double[] expected = {-2.0, -5.333333333333333, -4.333333333333333, -10.0,
                -4.666666666666667, -3.6666666666666665, -5.0, -3.6666666666666665,
                -4.666666666666667, -5.333333333333333, -3.0, -4.0, -7.333333333333333,
                -7.666666666666667, -4.0};
        double[] actual = MatveevDenisLab4.getMassiv();

        assertArrayEquals(expected, actual);
    }
}