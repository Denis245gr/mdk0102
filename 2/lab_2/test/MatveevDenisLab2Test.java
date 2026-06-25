import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class MatveevDenisLab2Test {

    MatveevDenisLab2 matveevDenisLab2 = new MatveevDenisLab2();

    @Test

    void shoultReturnMoreThan8() {
        int x = 12;
        String expected = "принадлежит";

        String result = matveevDenisLab2.checkNumberX(x);

        Assertions.assertEquals(expected, result);
    }
}