package Assignment12;

public class InterestCalculator {

    // Method with 'throws' (declares exception)
    public static double calculateInterest(double amount, double rate, int years)
            throws IllegalArgumentException {

        // Using 'throw' to create exception
        if (amount < 0 || rate < 0) {
            throw new IllegalArgumentException("Amount and rate must be positive");
        }

        return (amount * rate * years) / 100;
    }

    public static void main(String[] args) {
        try {
            double interest = calculateInterest(10000, 5, 2);
            System.out.println("Calculated Interest: " + interest);

            // Try invalid input
            double invalid = calculateInterest(-5000, 5, 2);
            System.out.println("Calculated Interest: " + invalid);

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: Amount and rate must be positive");
        }
    }
}