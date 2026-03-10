package model;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import java.math.RoundingMode;

import model.service.Transaction;

// Parent class Account created
public class Account {
    private String accountNumber; // Unique account number
    private static int accountCounter = 1; // Counter for generating unique account numbers
    private BigDecimal balance; // Account balance
    private String accountName; // Name of the account
    private List<Transaction>transactions;

    // Constructor with account name and initial deposit
    public Account(String name, BigDecimal initialDeposit) {
       
       
       /*  if (initialDeposit <= 0) {
            throw new IllegalArgumentException("Initial deposit cannot be zero or negative.");
        }*/
        this.accountNumber = generateAccountNumber();
        this.balance = initialDeposit.setScale(2, RoundingMode.HALF_UP);
        this.accountName = name;
        this.transactions = new ArrayList<>();
    }

    // Overloaded constructor with only initial deposit
    public Account(BigDecimal initialDeposit) {
        this("Default Account", initialDeposit);
    }

    // Generate account number using a combination of a counter and UUID for uniqueness
    private String generateAccountNumber() {
        return "ACC-" + (accountCounter++) + "-" + java.util.UUID.randomUUID().toString().substring(0, 8);
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getAccountBalance() {
        return balance;
    }

    public String getAccountName() {
        return accountName;
    }

    // Deposit logic
    public boolean deposit(BigDecimal amount) {
        if (amount== null || amount.compareTo(BigDecimal.ZERO) <=0 ) {
            System.out.println("Deposit failed: Amount must be greater than zero.");
            return false;
        }
        balance = balance.add(amount);
        //we add transaction in deposit logic
        transactions.add(new Transaction(Transaction.Type.DEPOSIT, amount, "Deposit to account"));
        return true;
    }

    // Withdrawal logic
    public boolean withdrawal(BigDecimal amount) {
        if (amount== null || amount.compareTo(balance) >=0 ) {
            System.out.println("Withdral failed: Amount must be greater than zero.");
            return false;
        }
       
        balance = balance.subtract(amount);
        //we add transaction in withdrwal logic
        transactions.add(new Transaction(Transaction.Type.WITHDRAWAL, amount, "Withdral from account"));
        return true;
    }
    //return the transactions list in read only mode
    public List<Transaction>getTransactions(){
        return transactions;
    }
}