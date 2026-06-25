import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Lab6Test {

    @Test
    void getMatrixA() {
        int[][] expected = {{19, 19, 19, 19, 19}, {38, 38, 38, 38, 38}, {57, 57, 57, 57, 57}, {76, 76, 76, 76, 76}};
        int[][] actual = Lab6.getMatrixA();

        assertArrayEquals(expected, actual);
    }

    @Test
    void getMatrixJ() {
        int[][] expected = {{0, 1, 2, 3, 4}, {1, 3, 5, 7, 9}, {2, 5, 8, 11, 14}, {3, 7, 11, 15, 19}};
        int[][] actual = Lab6.getMatrixJ();

        assertArrayEquals(expected, actual);

    }

    @Test
    void isCorrectValueN() {
        int expected = 4;
        int actual = Lab6.N;

        assertEquals(expected, actual);
    }

    @Test
    void isCorrectValueM() {
        int expected = 5;
        int actual = Lab6.M;

        assertEquals(expected, actual);
    }

    @Test
    void isCorrectMatrixA() {
        int[][] expected = {{19, 19, 19, 19, 19}, {38, 38, 38, 38, 38}, {57, 57, 57, 57, 57}, {76, 76, 76, 76, 76}};
        Lab6.getMatrixA();
        int[][] actual = Lab6.A;

        assertArrayEquals(expected, actual);
    }
}