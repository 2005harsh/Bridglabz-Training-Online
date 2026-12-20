
/*
 * Problem   : Calculate student and subject average marks.
 * Approach  : Use a 3x3 2D array to store marks.
 *             Calculate row averages for students.
 *             Calculate column averages for subjects.
 * Complexity: Time O(n * m), Space O(1) for a fixed 3x3 array.
 * Edge cases: Handles zero marks and decimal averages.
 */

public class StudentMarksAverage {

    public static void main(String[] args) {

        // Marks of 3 students in 3 subjects
        int[][] marks = {
            {80, 70, 90},
            {60, 80, 70},
            {100, 90, 80}
        };

        // Calculate student averages (row-wise)
        for (int i = 0; i < 3; i++) {

            int total = 0;

            for (int j = 0; j < 3; j++) {
                total += marks[i][j];
            }

            double average = (double) total / 3;

            System.out.printf("Student %d Avg: %.2f",
                    i + 1, average);

            if (i < 2) {
                System.out.print(" | ");
            }
        }

        System.out.println();

        // Calculate subject averages (column-wise)
        for (int j = 0; j < 3; j++) {

            int total = 0;

            for (int i = 0; i < 3; i++) {
                total += marks[i][j];
            }

            double average = (double) total / 3;

            System.out.printf("Subject %d Avg: %.2f",
                    j + 1, average);

            if (j < 2) {
                System.out.print(" | ");
            }
        }
    }
}
