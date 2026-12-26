import java.util.Scanner;

public class StudentGrades2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Invalid Number");
            sc.close();
            return;
        }

        int[][] marks = new int[number][3];
        double[] percentage = new double[number];
        char[] grade = new char[number];

        String[] subjects = {"Physics", "Chemistry", "Maths"};

        for (int i = 0; i < number; i++) {
            System.out.println("Student " + (i + 1));

            for (int j = 0; j < marks[i].length; j++) {
                System.out.print("Enter " + subjects[j] + " marks: ");
                marks[i][j] = sc.nextInt();

                if (marks[i][j] < 0 || marks[i][j] > 100) {
                    System.out.println("Invalid marks. Enter again.");
                    j--;
                }
            }
        }

        for (int i = 0; i < number; i++) {
            int total = 0;

            for (int j = 0; j < marks[i].length; j++) {
                total += marks[i][j];
            }

            percentage[i] = total / 3.0;

            if (percentage[i] >= 80) {
                grade[i] = 'A';
            } else if (percentage[i] >= 70) {
                grade[i] = 'B';
            } else if (percentage[i] >= 60) {
                grade[i] = 'C';
            } else if (percentage[i] >= 50) {
                grade[i] = 'D';
            } else if (percentage[i] >= 40) {
                grade[i] = 'E';
            } else {
                grade[i] = 'R';
            }
        }

        for (int i = 0; i < number; i++) {
            System.out.println("\nStudent " + (i + 1));

            for (int j = 0; j < marks[i].length; j++) {
                System.out.println(subjects[j] + ": " + marks[i][j]);
            }

            System.out.println("Percentage: " + percentage[i]);
            System.out.println("Grade: " + grade[i]);
        }

        sc.close();
    }
}
