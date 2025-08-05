import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] currencies = {"INR", "USD", "EUR", "GBP"};
        double[][] rates = {
            // INR     USD     EUR     GBP
            {1.0,    0.012,  0.011,  0.0096},  // INR to others
            {83.0,   1.0,    0.92,   0.80},    // USD to others
            {90.0,   1.08,   1.0,    0.87},    // EUR to others
            {104.0,  1.25,   1.15,   1.0}      // GBP to others
        };

        System.out.println("Available Currencies:");
        for (int i = 0; i < currencies.length; i++) {
            System.out.println(i + 1 + ". " + currencies[i]);
        }

        System.out.print("Select base currency (1-4): ");
        int baseIndex = scanner.nextInt() - 1;

        System.out.print("Select target currency (1-4): ");
        int targetIndex = scanner.nextInt() - 1;

        if (baseIndex < 0 || baseIndex >= currencies.length ||
            targetIndex < 0 || targetIndex >= currencies.length) {
            System.out.println("Invalid currency selection.");
            return;
        }

        System.out.print("Enter amount in " + currencies[baseIndex] + ": ");
        double amount = scanner.nextDouble();

        if (amount < 0) {
            System.out.println("Amount cannot be negative.");
            return;
        }

        double convertedAmount = amount * rates[baseIndex][targetIndex];

        System.out.printf("Converted Amount: %.2f %s\n", convertedAmount, currencies[targetIndex]);

        scanner.close();
    }
}