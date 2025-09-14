package edu.orion.bank;

public class TestBank {
    public static void main(String[] args) {
        // Superclass demo
        BankAccount acc1 = new BankAccount("Alice", "Smith", 1001);
        acc1.deposit(500);
        acc1.withdrawal(200);
        acc1.accountSummary();

        System.out.println();

        // Subclass demo with overdraft
        CheckingAccount acc2 = new CheckingAccount("Bob", "Johnson", 2002, 1.5);
        acc2.deposit(300);
        acc2.processWithdrawal(350); // overdraft should trigger with $30 fee
        acc2.displayAccount();
    }
}
