
/*
 * Problem   : Calculate full egg trays and leftover eggs.
 * Approach  : Divide total eggs by 12 to find complete trays.
 *             Use modulo operator to find leftover eggs.
 * Complexity: Time O(1), Space O(1)
 * Edge cases: Handles exact multiples of 12 and fewer than 12 eggs.
 */

public class EggCartonCounter {

    public static void main(String[] args) {

        int totalEggs = 149;

        // Each tray can hold 12 eggs
        int eggsPerTray = 12;

        // Calculate complete trays
        int fullTrays = totalEggs / eggsPerTray;

        // Calculate remaining loose eggs
        int leftoverEggs = totalEggs % eggsPerTray;

        // Display final result
        System.out.println("Total Eggs    : " + totalEggs);
        System.out.println("Full Trays(12): " + fullTrays);
        System.out.println("Leftover Eggs : " + leftoverEggs);
    }
}
