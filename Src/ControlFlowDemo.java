public class ControlFlowDemo {
    public static void main(String[] args) {
        int score = 85;
        boolean verified = true;
        double balance = 3000;
        int menu = 2;

        if (verified) {
            System.out.println("1. if -> Verified student");
        }
        if (balance >= 5000) {
            System.out.println("2. if-else -> Sufficient");
        } else {
            System.out.println("2. if-else -> Insufficient");
        }
        if (verified) {
            if (score >= 80) {
                System.out.println("3. nested-if -> VIP + Distinction");
            }
        }
        if (score >= 80) {
            System.out.println("4. ladder -> A");
        } else if (score >= 60) {
            System.out.println("4. ladder -> B");
        } else {
            System.out.println("4. ladder -> C");
        }
        switch (menu) {
            case 1:
                System.out.println("5. switch -> Data Bundle");
                break;
            case 2:
                System.out.println("5. switch -> Voice Combo");
                break;
            case 3:
                System.out.println("5. switch -> Fiber Top-Up");
                break;
            default:
                System.out.println("5. switch -> Invalid choice");
        }
        System.out.println("\n--- Without break (fall-through) ---");
        switch (menu) {
            case 1:
                System.out.println("Data Bundle");
            case 2:
                System.out.println("Voice Combo");
            case 3:
                System.out.println("Fiber Top-Up");
        }
    }
}