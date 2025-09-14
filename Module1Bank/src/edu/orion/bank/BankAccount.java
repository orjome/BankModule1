package edu.orion.bank;

public class BankAccount {
    private String firstName;
    private String lastName;
    private int accountID;
    private double balance;

    // Constructor: initialize balance to zero
    public BankAccount(String firstName, String lastName, int accountID) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.accountID = accountID;
        this.balance = 0.0;
    }

    // Deposit: add to existing balance
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }
        balance += amount;
        System.out.println("Deposited $" + String.format("%.2f", amount));
    }

    // Withdrawal: only if funds are available
    public void withdrawal(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds. Withdrawal canceled.");
            return;
        }
        balance -= amount;
        System.out.println("Withdrew $" + String.format("%.2f", amount));
    }

    // Setters/Getters
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public int getAccountID() { return accountID; }
    public void setAccountID(int accountID) { this.accountID = accountID; }

    public double getBalance() { return balance; }

    // Protected helper so subclasses (like CheckingAccount) can update balance if needed
    protected void setBalance(double newBalance) { this.balance = newBalance; }

    // Print account summary
    public void accountSummary() {
        System.out.println("=== Account Summary ===");
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Account ID: " + accountID);
        System.out.println("Balance: $" + String.format("%.2f", balance));
    }
}