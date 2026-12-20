
/*
 * Problem   : Detect the first danger spike in temperature readings.
 * Approach  : Traverse readings using a for loop.
 *             Skip glitches below -10 C using continue.
 *             Stop at the first reading above 8 C using break.
 * Complexity: Time O(n), Space O(1)
 * Edge cases: No spike -> All Safe, multiple spikes -> first spike only.
 */

public class TemperatureSpike {

    public static void main(String[] args) {

        int[] readings = {4, -15, 6, 9, 7, 11};

        boolean spikeFound = false;

        // Check each temperature reading
        for (int i = 0; i < readings.length; i++) {

            // Ignore invalid sensor readings
            if (readings[i] < -10) {
                System.out.println("Skipped Glitch : "
                        + readings[i] + " C");
                continue;
            }

            // Stop immediately if temperature exceeds 8 C
            if (readings[i] > 8) {
                System.out.println("Danger Spike Halted at Reading #"
                        + (i + 1) + " (" + readings[i] + " C)");

                spikeFound = true;
                break;
            }
        }

        // Print All Safe if no danger spike is found
        if (!spikeFound) {
            System.out.println("All Safe");
        }
    }
}
