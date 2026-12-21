
/*
 * Problem   : Calculate freight charges based on zone and shipment details.
 * Approach  : Find the zone rate and calculate the base charge.
 *             Add heavy-load and hazardous cargo fees.
 *             Apply priority multiplier if selected.
 * Complexity: Time O(1), Space O(1)
 * Edge cases: Handles different zones and optional surcharges.
 */

public class FreightTariff {

    public static void main(String[] args) {

        char zone = 'E';
        double weight = 60;
        boolean hazardous = true;
        boolean priority = true;

        double rate = 0;

        // Find the rate according to the destination zone
        switch (zone) {
            case 'N':
                rate = 12;
                break;
            case 'S':
                rate = 15;
                break;
            case 'E':
                rate = 18;
                break;
            case 'W':
                rate = 14;
                break;
            default:
                System.out.println("Invalid Zone");
                return;
        }

        // Calculate base charge
        double baseCharge = weight * rate;

        // Calculate heavy-load fee
        double heavyFee = 0;
        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        // Add hazardous cargo fee
        double hazardFee = 0;
        if (hazardous) {
            hazardFee = 500;
        }

        // Calculate combined charge
        double total = baseCharge + heavyFee + hazardFee;

        // Apply priority multiplier
        if (priority) {
            total = total * 1.25;
        }

        // Display final bill
        System.out.printf("Zone Base Charge : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Fee (10%%)  : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee: Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total   : Rs %.2f%n", total);
    }
}
