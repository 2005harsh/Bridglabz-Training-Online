
/*
 * Problem   : Calculate the smaller angle between clock hands.
 * Approach  : Calculate hour hand and minute hand positions.
 *             Find their absolute difference.
 *             If the angle exceeds 180, subtract it from 360.
 * Complexity: Time O(1), Space O(1)
 * Edge cases: Handles 12-hour clock positions and overlapping hands.
 */

public class ClockAngle {

    public static void main(String[] args) {

        int hour = 3;
        int minute = 30;

        // Calculate hour hand position
        double hourAngle = (hour % 12) * 30 + minute * 0.5;

        // Calculate minute hand position
        double minuteAngle = minute * 6;

        // Find the difference between both hands
        double angle = Math.abs(hourAngle - minuteAngle);

        // Find the smaller angle
        if (angle > 180) {
            angle = 360 - angle;
        }

        // Display the result
        System.out.printf(
                "Smaller Hand Angle at %d:%02d -> %.1f degrees%n",
                hour, minute, angle);
    }
}
