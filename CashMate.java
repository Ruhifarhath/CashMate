import java.util.Scanner;

public class CashMate {
    @SuppressWarnings("resource")
	public static void main(String[] args) {
        Account account = new Account("1234", 1000.0); // Example PIN & initial balance
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your 4-digit PIN: ");
        String inputPin = scanner.nextLine();

        if (!account.verifyPin(inputPin)) {
            System.out.println("Invalid PIN. Access denied.");
            return;
        }

        boolean run = true;
        while (run) {
            System.out.println("\nATM Menu:");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        System.out.println("Current Balance: $" + account.getBalance());
                        break;
                    case "2":
                        System.out.print("Enter deposit amount: ");
                        double depositAmount = Double.parseDouble(scanner.nextLine());
                        account.deposit(depositAmount);
                        System.out.println("Deposit successful.");
                        break;
                    case "3":
                        System.out.print("Enter withdrawal amount: ");
                        double withdrawAmount = Double.parseDouble(scanner.nextLine());
                        account.withdraw(withdrawAmount);
                        System.out.println("Withdrawal successful.");
                        break;
                    case "4":
                        System.out.println("Thank you for banking with CashMate!");
                        run = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a numeric value.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
