
/*
 * Problem   : Count frequency of each unique jersey number.
 * Approach  : Use a boolean array to track already-counted positions.
 *             Count occurrences using a nested for loop.
 *             Skip numbers that have already been printed.
 * Complexity: Time O(n^2), Space O(n)
 * Edge cases: Handles duplicate numbers and single-element arrays.
 */

public class JerseyFrequency {

    public static void main(String[] args) {

        int[] jerseys = {3, 1, 3, 2, 1, 3, 4};

        // Track which positions are already counted
        boolean[] counted = new boolean[jerseys.length];

        // Visit each jersey number
        for (int i = 0; i < jerseys.length; i++) {

            // Skip if this number was already counted
            if (counted[i]) {
                continue;
            }

            int count = 0;

            // Count occurrences of the current jersey number
            for (int j = 0; j < jerseys.length; j++) {

                if (jerseys[i] == jerseys[j]) {
                    count++;

                    // Mark this position as counted
                    counted[j] = true;
                }
            }

            // Print the frequency
            System.out.println(jerseys[i] + " -> "
                    + count + " player(s)");
        }
    }
}
