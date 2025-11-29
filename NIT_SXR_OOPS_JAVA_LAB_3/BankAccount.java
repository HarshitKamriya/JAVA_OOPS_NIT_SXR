/* Create a BankAccount class with private fiels
   --accountNumber, balance
   --provide getters and setters for balance
   --Ensure Withdrawal does not allow balance to gop to negative
   --Demonstarte deposit and withdrawal in main() */
public class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        if (initialBalance < 0) {
            System.out.println("Initial balance can't be negative. Setting to 0.");
            this.balance = 0;
        } else {
            this.balance = initialBalance;
        }
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Balance cannot be negative.");
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount + " Rupees");
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance! Withdrawal denied.");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " Rupees");
        }
    }

    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        BankAccount account = new BankAccount("123456789", 500.0);
        System.out.println("Initial balance: " + account.getBalance() + " Rupees");
        account.deposit(200);
        System.out.println("Balance after deposit: " + account.getBalance() + " Rupees");
        account.withdraw(100);
        System.out.println("Balance after withdrawal: " + account.getBalance() + " Rupees");
        account.withdraw(700);
        account.withdraw(-50);
    }
}
