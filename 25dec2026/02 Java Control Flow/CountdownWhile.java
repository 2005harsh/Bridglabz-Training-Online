import java.util.Scanner;

public class CountdownWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter countdown number: ");
        int number = sc.nextInt();

        while (number >= 1) {
            System.out.println(number);
            number--;
        }

        System.out.println("Rocket Launched!");

        sc.close();
    }
}
