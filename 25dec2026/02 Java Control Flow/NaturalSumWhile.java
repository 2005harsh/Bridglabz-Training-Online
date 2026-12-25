import java.util.Scanner;

public class NaturalSumWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number > 0) {
            int formulaSum = number * (number + 1) / 2;

            int sum = 0;
            int i = 1;

            while (i <= number) {
                sum = sum + i;
                i++;
            }

            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using while loop: " + sum);

            if (formulaSum == sum) {
                System.out.println("Both results are correct.");
            } else {
                System.out.println("Results are not matching.");
            }
        } else {
            System.out.println("Please enter a natural number.");
        }

        sc.close();
    }
}
