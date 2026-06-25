public class MatveevDenisLab5 {
    static int k = 4;
    static int c = 3;

    public static void main(String[] args) {
        float[] x = InputMassiv();
        Output(x, "x");

        System.out.println("F=" + getRes());
    }

    static double getRes() {
        float[] x = InputMassiv();
        double F = SummaMassiv(x, c, k) / (Step(c, k) * (Fact(c) - Fact(k)));

        return F;
    }

    //метод ввода массива
    static float[] InputMassiv() {
        float[] mas = {1, 6, 4, 9};

        return mas;
    }
    //метод вывода массива на экран
    static void Output(float[] mas, String str) {
        for (int i = 0; i < mas.length; i++) {
            System.out.println(str + "[" + i + "]=" + mas[i]);
        }
    }
    //метод нахождения суммы элементов массива
    static float SummaMassiv(float[] mas, int c, int k) {
        float Sum = 0;
        for (int i = 0; i < mas.length; i++) {
            Sum = Sum + Step(c - mas[i], k);
        }
        return Sum;
    }
    // метод (функция) Степень
    static float Step(float osn, int nn) {
        float st = 1;
        for (int i = 1; i <= nn; i++) {
            st = st * osn;
        }
        return st;
    }

    static double Fact(float nn) {
        double s = 1;
        for (int i = 1; i <= nn; i++) {
            s = s * i;
        }

        return s;
    }
}