
/*
 * Problem   : Calculate 6-month electricity average and peak usage.
 * Approach  : First pass calculates total and peak month.
 *             Second pass counts months above the average.
 * Complexity: Time O(n), Space O(1)
 * Edge cases: Handles equal readings and decimal averages.
 */

public class ElectricityAudit {

    public static void main(String[] args) {

        int[] units = {180, 220, 195, 310, 275, 200};

        int total = 0;
        int peak = units[0];
        int peakMonth = 1;

        // First pass: Calculate total and find peak month
        for (int i = 0; i < units.length; i++) {

            total += units[i];

            if (units[i] > peak) {
                peak = units[i];
                peakMonth = i + 1;
            }
        }

        double average = (double) total / units.length;

        // Second pass: Count months above average
        int aboveAverage = 0;

        for (int i = 0; i < units.length; i++) {

            if (units[i] > average) {
                aboveAverage++;
            }
        }

        // Display the final result
        System.out.printf("6-Month Average : %.2f units%n", average);
        System.out.println("Peak Month : Month " + peakMonth
                + " (" + peak + " units)");
        System.out.println("Above-Average Mos : " + aboveAverage);
    }
}
