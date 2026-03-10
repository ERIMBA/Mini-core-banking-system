package model.service;

import java.math.BigDecimal;

import model.Account;
import model.Customer;

// Bank service class
public class BankService {

    // Transfer method
    public String transfer(Customer fromCustomer, String fromAccNo, Customer toCustomer, String toAccNo, BigDecimal amount) {

        // Find the source account
        Account from = fromCustomer.findAccountByNumber(fromAccNo);
        if (from == null) {
            return "Source account not found!";
        }

        // Find the target account
        Account to = toCustomer.findAccountByNumber(toAccNo);
        if (to == null) {
            return "Target account not found!";
        }

        // Check if the amount is valid
        if (amount== null || amount.compareTo(BigDecimal.ZERO) <0 ) {
            return "Deposit failed: Invalid amount!";
         }

        // Check if there are sufficient funds in the source account
        if (!from.withdrawal(amount)) {
            return "Transaction failed: Insufficient funds in the source account.";
        }

        // Deposit the funds to the target account
        boolean depositSuccess = to.deposit(amount);
        
        

        // Handle deposit failure
        if (!depositSuccess) {
            // Roll back the funds to the source account
            from.deposit(amount);
            return "Transfer failed: Deposit to target account failed. Amount returned to source account.";
        }
        //record transfer transactions
        from.getTransactions().add(new Transaction(Transaction.Type.TRANSFER_OUT, amount, "Transfered to account: " + to.getAccountNumber()));
        to.getTransactions().add(new Transaction(Transaction.Type.TRANSFER_IN, amount, "Recieved from: " + from.getAccountNumber()));

        return "Transfer successful!";
    }
}
 