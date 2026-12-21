
/*
 * Problem   : Calculate the next calendar date.
 * Approach  : Find the number of days in the current month.
 *             Handle leap year February separately.
 *             Increase day or move to the next month/year.
 * Complexity: Time O(1), Space O(1)
 * Edge cases: Handles leap years, month changes and year rollover.
 */

public class NextDayCalculator {

    public static void main(String[] args) {

        int day = 28;
        int month = 2;
        int year = 2024;

        int daysInMonth = 0;

        // Check the number of days in the current month
        switch (month) {

            case 1: case 3: case 5: case 7:
            case 8: case 10: case 12:
                daysInMonth = 31;
                break;

            case 4: case 6: case 9: case 11:
                daysInMonth = 30;
                break;

            case 2:
                // Check whether the year is a leap year
                if ((year % 400 == 0) ||
                    (year % 4 == 0 && year % 100 != 0)) {
                    daysInMonth = 29;
                } else {
                    daysInMonth = 28;
                }
                break;

            default:
                System.out.println("Invalid Month");
                return;
        }

        // Calculate the next date
        if (day < daysInMonth) {
            day++;
        } else {
            day = 1;

            if (month == 12) {
                month = 1;
                year++;
            } else {
                month++;
            }
        }

        // Display next date
        System.out.printf("Next Date: %02d-%02d-%04d%n",
                day, month, year);
    }
}
