
/*
 * Problem   : Calculate the total bakery bill.
 * Approach  : Multiply bread and bun quantities by their prices.
 *             Add both subtotals and the fixed carry-bag fee.
 * Complexity: Time O(1), Space O(1)
 * Edge cases: Handles zero quantities and different order sizes.
 */

public class BakeryReceipt {

    public static void main(String[] args) {

        int loaves = 3;
        int buns = 4;

        double breadPrice = 40.00;
        double bunPrice = 15.00;
        double bagFee = 5.00;

        // Calculate item subtotals
        double breadTotal = loaves * breadPrice;
        double bunTotal = buns * bunPrice;

        // Calculate final payable amount
        double total = breadTotal + bunTotal + bagFee;

        // Display itemized receipt
        System.out.printf(
                "Bread Loaves (%d x Rs %.2f): Rs %.2f%n",
                loaves, breadPrice, breadTotal);

        System.out.printf(
                "Butter Buns (%d x Rs %.2f) : Rs %.2f%n",
                buns, bunPrice, bunTotal);

        System.out.printf("Carry Bag Fee           : Rs %.2f%n",
                bagFee);

        System.out.printf("Total Payable            : Rs %.2f%n",
                total);
    }
}
