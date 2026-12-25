import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double sum = 0;

        System.out.print("Enter a number (0 to stop): ");
        double number = sc.nextDouble();

        while (number != 0) {
            sum = sum + number;

            System.out.print("Enter a number (0 to stop): ");
            number = sc.nextDouble();
        }

        System.out.println("Sum of numbers: " + sum);

        sc.close();
    }
}
