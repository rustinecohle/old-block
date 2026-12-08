package com.smartbank.accounts;
public class AccountService {
    public void performInternalCheck(BankAccount account) {
        // Perform internal checks on the account
        // System.out.println("Performing internal checks for account: " + account.getAccountNumber());
        // Additional logic can be added here
    
        if(account==null){
            System.out.println("Account is null. Cannot perform checks.");
            return;
        }
        account.internalCheck();
        System.out.println("Internal checks completed for account: " + account.getAccountNumber());
    }
}
