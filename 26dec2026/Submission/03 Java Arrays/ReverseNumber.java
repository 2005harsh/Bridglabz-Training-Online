import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number < 0) {
            System.out.println("Invalid Number");
            sc.close();
            return;
        }

        int temp = number;
        int count = 0;

        if (temp == 0) {
            count = 1;
        } else {
            while (temp > 0) {
                count++;
                temp /= 10;
            }
        }

        int[] digits = new int[count];
        int[] reverse = new int[count];

        for (int i = 0; i < digits.length; i++) {
            digits[i] = number % 10;
            number /= 10;
        }

        for (int i = 0; i < digits.length; i++) {
            reverse[i] = digits[i];
        }

        System.out.print("Reversed Number: ");

        for (int i = 0; i < reverse.length; i++) {
            System.out.print(reverse[i]);
        }

        sc.close();
    }
}
