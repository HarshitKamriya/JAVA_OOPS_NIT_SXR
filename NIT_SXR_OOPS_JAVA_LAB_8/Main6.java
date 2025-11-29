import java.util.Scanner;

// Custom Exception for Invalid PIN
class InvalidPinException extends Exception {
    public InvalidPinException(String message) {
        super(message);
    }
}

// Custom Exception for Insufficient Funds
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

// ATM Class
class ATM {
    private String accountNumber;
    private int pin;
    private double balance;

    // Constructor
    public ATM(String accountNumber, int pin, double initialBalance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = initialBalance;
    }

    // Authenticate user
    public void authenticate(int enteredPin) throws InvalidPinException {
        if (enteredPin != pin) {
            throw new InvalidPinException("Invalid PIN! Authentication failed.");
        } else {
            System.out.println("Authentication successful.");
        }
    }

    // Withdraw method
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds! Available balance: $" + balance);
        }
        balance -= amount;
        System.out.println("Withdrawal successful! Amount withdrawn: $" + amount);
        checkBalance();
    }

    // Check balance
    public void checkBalance() {
        System.out.println("Available balance: $" + balance);
    }
}

// Main Class
public class Main6 {
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Scanner sc = new Scanner(System.in);
        ATM atm = new ATM("ACC123", 1234, 2000.0); // Example account

        try {
            System.out.print("Enter PIN: ");
            int enteredPin = sc.nextInt();
            atm.authenticate(enteredPin); // May throw InvalidPinException

            System.out.print("Enter amount to withdraw: $");
            double amount = sc.nextDouble();
            atm.withdraw(amount); // May throw InsufficientFundsException

        } catch (InvalidPinException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        } finally {
            System.out.println("ATM session ended.");
            sc.close();
        }
    }
}
