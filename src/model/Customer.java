package model;

import java.util.ArrayList;
import java.util.List;

// We create the Customer class
public class Customer {

    private String customerId; // Renamed from CustomerID
    private String customerName; // Renamed from CustomerName
    private String customerPhoneNumber; // Renamed from CustomerPhoneNumber
    private List<Account> accounts;

    // Constructor for the Customer class (with all parameters)
    public Customer(String customerName, String customerPhoneNumber, List<Account> accounts) {
        this.customerId = generateCustomerId();
        this.customerName = customerName;
        this.customerPhoneNumber = customerPhoneNumber;
        this.accounts = (accounts != null) ? accounts : new ArrayList<>();
    }

    // Overloaded constructor (with only customerName and customerPhoneNumber)
    public Customer(String customerName, String customerPhoneNumber) {
        this.customerId = generateCustomerId();
        this.customerName = customerName;
        this.customerPhoneNumber = customerPhoneNumber;
        this.accounts = new ArrayList<>();
    }

    // Generate the customer ID
    private String generateCustomerId() {
        return "CUS" + System.currentTimeMillis();
    }

    // Add account to the customer (we add account to the ArrayList that belongs to the customer)
    public void addAccount(Account account) {
        accounts.add(account);
    }

    // Getters
    public String getCustomerId() { // Renamed from getCustomerID
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerPhoneNumber() {
        return customerPhoneNumber;
    }

    // Search for an account from the list by account number
    public Account findAccountByNumber(String accountNumber) {
        // Loop through the accounts list
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        // Not found
        return null;
    }

    // Return an immutable copy of the accounts list
    public List<Account> getAccounts() {
        return List.copyOf(accounts);
    }
}
