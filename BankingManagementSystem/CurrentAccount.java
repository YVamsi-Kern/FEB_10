public class CurrentAccount extends BankAccount {

    public CurrentAccount(String accNo, double balance) {
        super(accNo, balance);
    }

    @Override
    public void withdraw(double amount) {
        setBalance(getBalance() - amount);
        transactions.add("Withdrawn (Overdraft allowed): " + amount);
    }
}
