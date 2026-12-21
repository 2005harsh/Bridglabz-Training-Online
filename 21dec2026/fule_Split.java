
/*
 * Problem   : Calculate fuel required and cost per friend.
 * Approach  : Divide distance by mileage to find fuel needed.
 *             Multiply fuel by petrol price to get total cost.
 *             Divide total cost equally among friends.
 * Complexity: Time O(1), Space O(1)
 * Edge cases: Mileage and number of friends must be greater than zero.
 */

public class FuelCostCalculator {

    public static void main(String[] args) {

        double distance = 240.0;
        double mileage = 16.0;
        double petrolPrice = 96.0;
        int friends = 4;

        // Validate input values
        if (mileage <= 0 || friends <= 0) {
            System.out.println("Invalid Input");
            return;
        }

        // Calculate required fuel
        double fuelNeeded = distance / mileage;

        // Calculate total petrol cost
        double totalCost = fuelNeeded * petrolPrice;

        // Calculate equal share per friend
        double sharePerHead = totalCost / friends;

        // Display final details
        System.out.printf("Fuel Needed     : %.2f L%n",
                fuelNeeded);

        System.out.printf("Total Fuel Cost : Rs %.2f%n",
                totalCost);

        System.out.printf("Share Per Head  : Rs %.2f%n",
                sharePerHead);
    }
}
