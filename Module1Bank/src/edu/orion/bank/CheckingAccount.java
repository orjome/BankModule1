package edu.orion.bank;

public class CheckingAccount extends BankAccount {
    private double interestRate; // as a percent, e.g., 1.5 means 1.5%

    public CheckingAccount(String firstName, String lastName, int accountID, double interestRate) {
        super(firstName, lastName, accountID);
        this.interestRate = interestRate;
    }

    // Allows overdraft and charges $30 fee if amount exceeds current balance
    public void processWithdrawal(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return;
        }
        double current = getBalance();
        if (amount <= current) {
            // normal withdrawal
            super.withdrawal(amount);
        } else {
            // overdraft scenario
            double fee = 30.0;
            double newBalance = current - amount - fee;
            setBalance(newBalance); // use protected helper from superclass
            System.out.println("Overdraft! Withdrawal: $" + String.format("%.2f", amount) + 
                               " + $" + String.format("%.2f", fee) + " fee applied.");
            System.out.println("New balance (negative indicates overdraft): $" + String.format("%.2f", newBalance));
        }
    }

    // Displays all superclass details plus interest rate
    public void displayAccount() {
        accountSummary();
        System.out.println("Interest Rate: " + String.format("%.2f", interestRate) + "%");
    }
}
