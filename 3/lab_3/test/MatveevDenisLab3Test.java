import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MatveevDenisLab3Test {

    MatveevDenisLab3 matveevDenisLab3 = new MatveevDenisLab3();

    @Test
    void testF() {
        int expected = 6;
        int actual = matveevDenisLab3.f(1234);

        assertEquals(expected, actual);
    }

    @Test
    void testFunc() {
        int expected = 1234;
        int actual = matveevDenisLab3.func(4321);

        assertEquals(expected, actual);
    }
}