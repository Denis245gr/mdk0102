import java.util.Scanner;

public class RightProgram {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число x = ");
        double x = scanner.nextDouble();

        if (x >= -12 && x <= -2)
            System.out.println("принадлежит");

        else if (x >= 4 && x <= 13)
            System.out.println("принадлежит");
        else
            System.out.println("не принадлежит");

    }
}
