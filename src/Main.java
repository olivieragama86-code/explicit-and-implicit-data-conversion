import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US); // decimals shown with a dot
        Scanner input = new Scanner(System.in);

        System.out.print("Number of customers: ");
        int count = Integer.parseInt(input.nextLine().trim());

        String[] names = new String[count];
        int[] deposits = new int[count];
        double[] interests = new double[count];

        System.out.print("Annual interest rate in % (e.g. 5.5): ");
        double rate = Double.parseDouble(input.nextLine().trim());

        // 1. Accept customer deposit information
        for (int i = 0; i < count; i++) {
            System.out.print("\nName of customer " + (i + 1) + ": ");
            names[i] = input.nextLine();
            System.out.print("Deposit (whole number): ");
            deposits[i] = Integer.parseInt(input.nextLine().trim());

            // 2. Calculate interest
            double amount = deposits[i];          // automatic: int -> double (safe)
            interests[i] = amount * rate / 100;
        }

        // 3. Summary report
        long totalDeposits = 0;
        double totalInterest = 0;
        long sumOfRounded = 0;

        System.out.println("\n===== MANAGEMENT REPORT =====");
        for (int i = 0; i < count; i++) {
            long rounded = Math.round(interests[i]);  // double -> nearest whole number
            int truncated = (int) interests[i];       // manual: double -> int (decimals lost)

            System.out.println("\nCustomer: " + names[i]);
            System.out.println("Deposit: " + deposits[i]);
            System.out.printf("Exact interest: %.2f%n", interests[i]);
            System.out.println("Rounded interest: " + rounded);
            System.out.println("Truncated with (int): " + truncated);
            System.out.printf("Difference due to rounding: %.2f%n", rounded - interests[i]);

            totalDeposits += deposits[i];             // automatic: int -> long (safe)
            totalInterest += interests[i];
            sumOfRounded += rounded;
        }

        System.out.println("\n----- TOTALS -----");
        System.out.println("Total deposits: " + totalDeposits);
        System.out.printf("Total exact interest: %.2f%n", totalInterest);
        System.out.println("Total rounded at the end: " + Math.round(totalInterest));
        System.out.println("Sum of rounded values: " + sumOfRounded);

        // 4. Type conversion demonstration
        System.out.println("\n===== TYPE CONVERSION =====");
        int number = 100;
        long asLong = number;       // automatic, no loss
        double asDouble = number;   // automatic, no loss
        System.out.println("Safe: int " + number + " -> long " + asLong + " -> double " + asDouble);

        double value = 99.99;
        int cut = (int) value;      // manual cast required
        System.out.println("Manual: double " + value + " -> int " + cut);

        int big = 16777217;
        float asFloat = big;        // automatic, but precision is lost
        System.out.println("Warning: int " + big + " -> float " + (int) asFloat);

        input.close();
    }
}