import java.util.Scanner;

public class WrongProgram {
    public static void Main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число x = ");
        double x = scanner.nextDouble();
        if (x < 4)
            if (x <= -2)
                if (x >= -12)
                    System.out.println("принадлежит");
                else
                    System.out.println("не принадлежит");

    }
}
