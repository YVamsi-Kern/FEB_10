import java.util.ArrayList;

public abstract class BankAccount {

    private double balance;
    protected String accountNumber;
    protected ArrayList<String> transactions = new ArrayList<>();

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        if (balance >= 0) {
            this.balance = balance;
        }
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add("Deposited: " + amount);
        }
    }

    public abstract void withdraw(double amount)
            throws InsufficientBalanceException;

    public void showTransactions() {
        for (String t : transactions) {
            System.out.println(t);
        }
    }
}
