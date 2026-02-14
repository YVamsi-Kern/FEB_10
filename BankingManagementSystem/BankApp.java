import java.util.HashMap;
import java.util.Scanner;

public class BankApp {

    static HashMap<String, BankAccount> accounts = new HashMap<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Account Number: ");
                    String accNo = sc.next();
                    System.out.print("Initial Balance: ");
                    double bal = sc.nextDouble();
                    System.out.print("Type (1-Savings, 2-Current): ");
                    int type = sc.nextInt();

                    if (type == 1)
                        accounts.put(accNo, new SavingsAccount(accNo, bal));
                    else
                        accounts.put(accNo, new CurrentAccount(accNo, bal));

                    System.out.println("Account Created Successfully!");
                    break;

                case 2:
                    System.out.print("Account Number: ");
                    accNo = sc.next();
                    System.out.print("Amount: ");
                    double dep = sc.nextDouble();
                    accounts.get(accNo).deposit(dep);
                    System.out.println("Deposit Successful!");
                    break;

                case 3:
                    try {
                        System.out.print("Account Number: ");
                        accNo = sc.next();
                        System.out.print("Amount: ");
                        double wd = sc.nextDouble();
                        accounts.get(accNo).withdraw(wd);
                        System.out.println("Withdraw Successful!");
                    } catch (InsufficientBalanceException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.print("Account Number: ");
                    accNo = sc.next();
                    System.out.println(
                        "Balance: " + accounts.get(accNo).getBalance());
                    break;

                case 5:
                    System.out.print("Account Number: ");
                    accNo = sc.next();
                    accounts.get(accNo).showTransactions();
                    break;

                case 6:
                    System.out.println("Thank you! Program ended.");
                    sc.close();
                    return;
            }
        }
    }
}
