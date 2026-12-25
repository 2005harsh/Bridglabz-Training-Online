import java.util.Scanner;

public class SumUntilNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double sum = 0;

        while (true) {
            System.out.print("Enter a number: ");
            double number = sc.nextDouble();

            if (number <= 0) {
                break;
            }

            sum = sum + number;
        }

        System.out.println("Sum of numbers: " + sum);

        sc.close();
    }
}
