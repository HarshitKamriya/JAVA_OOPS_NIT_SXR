import java.util.Scanner;

// Custom Exception for Invalid Deposit
class InvalidDepositException extends Exception {
    public InvalidDepositException(String message) {
        super(message);
    }
}

// Custom Exception for Insufficient Funds
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

// BankAccount class
class BankAccount {
    private String accountNumber;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    // Deposit method
    public void deposit(double amount) throws InvalidDepositException {
        if (amount < 0) {
            throw new InvalidDepositException("Deposit amount cannot be negative!");
        }
        balance += amount;
        System.out.println("Deposited: $" + amount);
        checkBalance();
    }

    // Withdraw method
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds! Available balance: $" + balance);
        }
        balance -= amount;
        System.out.println("Withdrawn: $" + amount);
        checkBalance();
    }

    // Check balance method
    public void checkBalance() {
        System.out.println("Available Balance: $" + balance);
        System.out.println("-----------------------------");
    }
}

// Main class to test
public class Main4 {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Scanner sc = new Scanner(System.in);

        BankAccount account = new BankAccount("ACC123", 1000.0);
        System.out.println("Bank Account Created. Initial Balance: $1000.0");
        System.out.println("-----------------------------");

        while (true) {
            System.out.println("Choose an operation: 1-Deposit  2-Withdraw  3-Check Balance  4-Exit");
            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter amount to deposit: $");
                        double depositAmount = sc.nextDouble();
                        account.deposit(depositAmount);
                        break;

                    case 2:
                        System.out.print("Enter amount to withdraw: $");
                        double withdrawAmount = sc.nextDouble();
                        account.withdraw(withdrawAmount);
                        break;

                    case 3:
                        account.checkBalance();
                        break;

                    case 4:
                        System.out.println("Exiting...");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }
            } catch (InvalidDepositException | InsufficientFundsException e) {
                System.out.println("Error: " + e.getMessage());
                System.out.println("-----------------------------");
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
                System.out.println("-----------------------------");
                sc.nextLine(); // Clear input buffer
            }
        }
    }
}
