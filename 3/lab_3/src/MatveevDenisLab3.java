public class MatveevDenisLab3 {

    int f(int x) {
        int sum = 0;

        while (x > 0) {
            int digit = x % 10;
            if (digit % 2 == 0) {
                sum += digit;
            }
            x /= 10;
        }

        return sum;
    }

    int func(int x) {
        if (x < 1000 || x > 9999) {
            return -1;
        }

        int a = x / 1000;
        int b = (x / 100) % 10;
        int c = (x / 10) % 10;
        int d = x % 10;

        int temp;
        if (a > b) { temp = a; a = b; b = temp; }
        if (b > c) { temp = b; b = c; c = temp; }
        if (c > d) { temp = c; c = d; d = temp; }
        if (a > b) { temp = a; a = b; b = temp; }
        if (b > c) { temp = b; b = c; c = temp; }
        if (a > b) { temp = a; a = b; b = temp; }


        if (a == 0) {
            if (b != 0) {
                int t = a;
                a = b;
                b = t;
            } else if (c != 0) {
                int t = a;
                a = c;
                c = t;
            } else if (d != 0) {
                int t = a;
                a = d;
                d = t;
            }
        }

        String otvet = "" + a + b + c + d;
        int finalNumber = Integer.parseInt(otvet);

        return finalNumber;
    }

}
