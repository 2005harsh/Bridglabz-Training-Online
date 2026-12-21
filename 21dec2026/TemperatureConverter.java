
/*
 * Problem   : Convert Celsius temperature into Fahrenheit.
 * Approach  : Apply the Celsius-to-Fahrenheit conversion formula.
 *             Check whether temperature is at least 37.5 C.
 *             Display Normal Reading or Fever Alert.
 * Complexity: Time O(1), Space O(1)
 * Edge cases: Handles decimal temperatures and threshold values.
 */

public class TemperatureConverter {

    public static void main(String[] args) {

        double celsius = 38.0;

        // Convert Celsius into Fahrenheit
        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;

        String status;

        // Check temperature condition
        if (celsius >= 37.5) {
            status = "Fever Alert";
        } else {
            status = "Normal Reading";
        }

        // Display temperature details
        System.out.printf("Celsius    : %.2f C%n", celsius);
        System.out.printf("Fahrenheit : %.2f F%n", fahrenheit);
        System.out.println("Status     : " + status);
    }
}

