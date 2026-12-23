
import java.util.Scanner;

public class UniversityStanding {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int m1, m2, m3;
        double total, percentage, score;
        String standing;

        System.out.print("Enter three subject marks: ");

        m1 = sc.nextInt();
        m2 = sc.nextInt();
        m3 = sc.nextInt();


        total = m1 + m2 + m3;
        percentage = total / 3.0;


        score = percentage / 10.0;


        if (m1 < 40 || m2 < 40 || m3 < 40) {

            standing = "Fail";

        }
        else if (score >= 8.5 &&
                m1 >= 50 && m2 >= 50 && m3 >= 50) {

            standing = "First Division with Distinction";

        }
        else if (score >= 6.0) {

            standing = "First Division";

        }
        else if (score >= 4.0) {

            standing = "Pass";

        }
        else {

            standing = "Fail";
        }


        System.out.printf("Percentage: %.2f%% | ", percentage);
        System.out.printf("Score: %.2f/10 | ", score);
        System.out.println("Standing: " + standing);

        sc.close();
    }
}
