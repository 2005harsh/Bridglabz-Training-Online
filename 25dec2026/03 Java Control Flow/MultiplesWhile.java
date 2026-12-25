import java.util.Scanner;

public class MultiplesWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive number below 100: ");
        int number = sc.nextInt();

        if (number > 0 && number < 100) {
            int counter = number;

            System.out.println("Multiples of " + number + " below 100:");

            while (counter < 100) {
                System.out.println(counter);
                counter = counter + number;
            }
        } else {
            System.out.println("Please enter a number between 1 and 99.");
        }

        sc.close();
    }
}
