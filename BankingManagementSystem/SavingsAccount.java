public class SavingsAccount extends BankAccount {

    public SavingsAccount(String accNo, double balance) {
        super(accNo, balance);
    }

    @Override
    public void withdraw(double amount)
            throws InsufficientBalanceException {

        if (amount <= getBalance()) {
            setBalance(getBalance() - amount);
            transactions.add("Withdrawn: " + amount);
        } else {
            throw new InsufficientBalanceException(
                    "Savings Account: Insufficient balance!");
        }
    }
}
