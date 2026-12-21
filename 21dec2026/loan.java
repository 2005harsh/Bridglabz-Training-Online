
/*
 * Problem   : Classify a loan application based on financial details.
 * Approach  : Check credit score, annual income and debt ratio.
 *             Reject score below 600.
 *             Check Prime and Standard approval conditions.
 *             Otherwise, send the application for Manual Review.
 * Complexity: Time O(1), Space O(1)
 * Edge cases: Handles rejected and borderline applications.
 */

public class LoanApproval {

    public static void main(String[] args) {

        int creditScore = 780;
        double income = 900000;
        double debtRatio = 32;

        String decision;

        // Check loan approval conditions
        if (creditScore < 600) {

            decision = "Rejected";

        } else if (creditScore >= 750 && debtRatio <= 40) {

            decision = "Approved (Prime 9.0%)";

        } else if (creditScore >= 600 &&
                   creditScore <= 749 &&
                   debtRatio <= 35 &&
                   income >= 400000) {

            decision = "Approved (Standard 11.5%)";

        } else {

            decision = "Manual Review";
        }

        // Display loan decision
        System.out.println("Loan Decision: " + decision);
    }
}
