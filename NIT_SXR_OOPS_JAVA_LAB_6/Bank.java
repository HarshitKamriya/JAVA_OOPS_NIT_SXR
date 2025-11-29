//Create a bank class with inner class accounts , Bank can open accounts and display details
public class Bank {
    class Accounts {
        private String accountHolderName;
        private int accountNumber;
        private double balance;

        public Accounts(String name, int number, double balance) {
            this.accountHolderName = name;
            this.accountNumber = number;
            this.balance = balance;
        }
        public void display() {
            System.out.println("Account Holder: " + accountHolderName);
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Balance: " + balance);
            System.out.println("---------------------------");
        }
    }

    private Accounts currentAccount;
    public void openAccount(String name, int number, double balance) {
        currentAccount = new Accounts(name, number, balance);
        System.out.println("Account opened for " + name);
    }
    public void displayAccount() {
        if (currentAccount != null) {
            currentAccount.display();
        } else {
            System.out.println("No account to display.");
        }
    }
    public static void main(String[] args) {
        System.out.println("Name : Harshit Kamriya");
        System.out.println("Enrollement:  2024BITE037");
        Bank bank = new Bank();

        bank.openAccount("Aman", 1001, 5000.75);
        bank.displayAccount();

        bank.openAccount("Naveen", 1002, 3500.00);
        bank.displayAccount();
    }
}
