
/*
 * Problem   : Calculate annual income tax using progressive tax slabs.
 * Approach  : Calculate tax separately for each income slab.
 *             Add 4% health and education cess on base tax.
 *             Subtract total tax from annual income.
 * Complexity: Time O(1), Space O(1)
 * Edge cases: Income up to Rs 300000 is completely tax-free.
 */

public class IncomeTaxCalculator {

    public static void main(String[] args) {

        double income = 1400000.00;
        double baseTax = 0;

        // Calculate tax using progressive slabs

        // First slab: Up to Rs 300000 - 0% tax
        if (income > 300000) {
            baseTax += 0;
        }

        // Second slab: Rs 300001 to Rs 700000 - 5%
        if (income > 300000) {
            double amount = Math.min(income, 700000) - 300000;
            baseTax += amount * 0.05;
        }

        // Third slab: Rs 700001 to Rs 1200000 - 10%
        if (income > 700000) {
            double amount = Math.min(income, 1200000) - 700000;
            baseTax += amount * 0.10;
        }

        // Fourth slab: Above Rs 1200000 - 15%
        if (income > 1200000) {
            double amount = income - 1200000;
            baseTax += amount * 0.15;
        }

        // Calculate 4% health and education cess
        double cess = baseTax * 0.04;

        // Calculate total tax and take-home income
        double totalTax = baseTax + cess;
        double takeHome = income - totalTax;

        // Display final tax details
        System.out.printf("Base Tax     : Rs %.2f%n", baseTax);
        System.out.printf("Cess (4%%)    : Rs %.2f%n", cess);
        System.out.printf("Total Tax    : Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home: Rs %.2f%n", takeHome);
    }
}
