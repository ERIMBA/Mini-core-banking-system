import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import model.Account;
import model.Customer;
import model.service.BankService;
import model.service.Transaction;

public class Main {
    public static void main(String[] args) {

        // Customer object created
        Customer customer1 = new Customer("Joseph Mwenda", "0743542567");
        // Account objects created
        Account account1 = new Account(new BigDecimal("10000"));
        Account account2 = new Account( new BigDecimal("5000"));
      
        // Add accounts to the customer
        customer1.addAccount(account1);
        customer1.addAccount(account2);

        System.out.println("\nAccounts Created Successfully!");
        System.out.println("========== Account Details ==========\n");

        // Display account details

        System.out.println("Customer ID: " + customer1.getCustomerId());
        System.out.println("Customer Name: " + customer1.getCustomerName());
        System.out.println("Customer Phone Number: " + customer1.getCustomerPhoneNumber());
        System.out.println("\nCustomer's Accounts:\n");
        

        for (Account acc : customer1.getAccounts()) {
            System.out.println("Account Number: " + acc.getAccountNumber());
            System.out.println("Account Balance: " + acc.getAccountBalance());
            System.out.println("\n-----------------------------");
        }

        // Withdrawal testing
          account1.withdrawal(new BigDecimal("1000"));
          System.out.println("\nWithdrawal of 1000 from account1 successful!");            
        System.out.println("Your acount1 Balance is: " + account1.getAccountBalance());

        //customer2 accounts
        //second customer with one account
        System.out.println("\n-----------------------------");
        System.out.println("customer2 details");
        List<Account> accounts1 = new ArrayList<>();
        accounts1.add(new Account("Savings", new BigDecimal("1000")));
        Customer customer2 = new Customer("Joseph", "0743542567", accounts1);
        //customer2 detaills
        System.out.println("Customer ID: " + customer2.getCustomerId());
        System.out.println("Customer Name: " + customer2.getCustomerName());
        System.out.println("Customer Phone Number: " + customer2.getCustomerPhoneNumber());
        System.out.println("\nCustomer's Accounts:\n");
        for (Account acc : customer2.getAccounts()) {
            System.out.println("Account Number: " + acc.getAccountNumber());
            System.out.println("Account Balance: " + acc.getAccountBalance());
            System.out.println("\n-----------------------------");
        }



        // Transfer funds from one account to another
        

        BankService bankService = new BankService();
        System.out.println("\n-----------------------------");
        System.out.println("Transfer of 5000 from account 1 to account 2 initiated...");
        String transResults = bankService.transfer(
            customer1, account1.getAccountNumber(), 
            customer2, accounts1.get(0).getAccountNumber(), 
            new BigDecimal("5000")
        );
        System.out.println(transResults);

        System.out.println("Your balances:");
        System.out.println("Customer 1 account1: " + account1.getAccountBalance());
        System.out.println("Customer 2 account: " + accounts1.get(0).getAccountBalance());

        //print transaction history for account one
        System.out.println("Transaction history for account1: ");
        for(Transaction t : account1.getTransactions()){
            System.out.println(t);
        }
    }
}
