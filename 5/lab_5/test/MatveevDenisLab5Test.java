import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MatveevDenisLab5Test {

    @Test
    void testGetRes() {
        double expected = -0.9561042524005487;
        double actual = MatveevDenisLab5.getRes();

        assertEquals(expected, actual);
    }

    @Test
    void testInputMassiv() {
        float[] expected = {1, 6, 4, 9};
        float[] actual = MatveevDenisLab5.InputMassiv();

        assertArrayEquals(expected, actual);
    }

    @Test
    void testSummaMassiv() {
        float[] mas = {1, 6, 4, 9};
        int c = 3;
        int k = 4;

        double expected = 1394.0;
        double actual = MatveevDenisLab5.SummaMassiv(mas, c, k);

        assertEquals(expected, actual);
    }

    @Test
    void testStep() {
        float expected = 4.0f;
        float actual = MatveevDenisLab5.Step(2, 2);

        assertEquals(expected, actual);
    }

    @Test
    void testFact() {
        double expected = 120.0;
        double actual = MatveevDenisLab5.Fact(5);

        assertEquals(expected, actual);
    }

    @Test
    void isCorrectVariableC() {
        int expected = 3;
        int actual = MatveevDenisLab5.c;

        assertEquals(expected, actual);
    }

    @Test
    void isCorrectVariableK() {
        int expected = 4;
        int actual = MatveevDenisLab5.k;

        assertEquals(expected, actual);
    }
}