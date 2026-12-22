import java.util.Scanner;

public class SmartKioskCheckout {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== SMART KIOSK MENU ===");
        System.out.println("1. Data Bundle   - UGX 5,000");
        System.out.println("2. Voice Combo   - UGX 10,000");
        System.out.println("3. Fiber Top-Up  - UGX 25,000");
        System.out.print("Select package (1-3): ");
        int choice = input.nextInt();

        double price = 0.0;
        String packageName = "";

        switch (choice) {
            case 1:
                price = 5000.0;
                packageName = "Data Bundle";
                break;
            case 2:
                price = 10000.0;
                packageName = "Voice Combo";
                break;
            case 3:
                price = 25000.0;
                packageName = "Fiber Top-Up";
                break;
            default:
                System.out.println("Invalid choice. Exiting.");
                input.close();
                return;
        }

        System.out.print("Are you a verified student? (true/false): ");
        boolean isVerified = input.nextBoolean();

        System.out.print("Enter wallet balance (UGX): ");
        double balance = input.nextDouble();

        double payable = price;
        if (isVerified) {
            if (price >= 10000.0) {
                double discount = price * 0.12;
                payable = price - discount;
                System.out.printf("Verified student discount applied: UGX %,.2f%n", discount);
            }
        }

        System.out.printf("Package: %s%n", packageName);
        System.out.printf("Payable amount: UGX %,.2f%n", payable);

        if (balance >= payable) {
            balance -= payable;
            System.out.printf("Payment successful! Remaining balance: UGX %,.2f%n", balance);
        } else {
            System.out.printf("Insufficient funds! You need UGX %,.2f more.%n",
                              payable - balance);
        }

        input.close();
    }
}