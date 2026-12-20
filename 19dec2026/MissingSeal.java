
/*
 * Problem   : Find the missing number from 1 to N.
 * Approach  : Calculate the expected sum using N * (N + 1) / 2.
 *             Calculate the actual sum of array elements.
 *             Subtract actual sum from expected sum.
 * Complexity: Time O(n), Space O(1)
 * Edge cases: Works when the first or last number is missing.
 */

public class MissingSealNumber {

    public static void main(String[] args) {

        int[] seals = {1, 2, 4, 5, 6};

        // Total sequence length including the missing number
        int n = seals.length + 1;

        // Calculate expected sum from 1 to N
        int expectedSum = n * (n + 1) / 2;

        // Calculate actual sum of scanned seals
        int actualSum = 0;

        for (int i = 0; i < seals.length; i++) {
            actualSum += seals[i];
        }

        // Find the missing number
        int missingNumber = expectedSum - actualSum;

        // Display the result
        System.out.println("Missing Seal Number: " + missingNumber);
    }
}
