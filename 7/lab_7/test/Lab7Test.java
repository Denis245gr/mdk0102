import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Lab7Test {

    @Test
    void countRowsWithoutZero() {
        int expected = 2;
        int actual = Lab7.countRowsWithoutZero(Lab7.matrix);

        assertEquals(expected, actual);
    }

    @Test
    void sumOfMinMaxInEachRow() {
        double[] expected = {-9.0, -2.0, 2.0, 0.0};
        double[] actual = Lab7.sumOfMinMaxInEachRow(Lab7.matrix);

        assertArrayEquals(expected, actual);
    }

    @Test
    void isCorrectMatrix() {
        double[][] expected = {
                {2, 5, 0, 6, 1, -15},
                {-10, 8, 7, 2, 6, 4},
                {-6, 2, 0, 6, 8, 0},
                {-2, 6, 7, 9, 3, -9}
        };
        double[][] actual = Lab7.matrix;

        assertArrayEquals(expected, actual);
    }

    @Test
    void negativeTestCountRowsWithoutZero() {
        int expected = 6;
        int actual = Lab7.countRowsWithoutZero(Lab7.matrix);

        assertEquals(expected, actual);
    }

    @Test
    void negativeTestSumOfMinMaxInEachRow() {
        double[] expected = {-9.0, 2.0, 2.0, 0.0};
        double[] actual = Lab7.sumOfMinMaxInEachRow(Lab7.matrix);

        assertArrayEquals(expected, actual);
    }


}