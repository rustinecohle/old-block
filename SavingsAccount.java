package com.smartbank.savings;
import com.smartbank.accounts.BankAccount;
public class SavingsAccount extends BankAccount {
    public SavingsAccount(String accountNumber, String accountHolderName, String gender, double startingDeposit, int pin, double annualInterestRate) {
        super(accountNumber, accountHolderName, gender, startingDeposit, pin, annualInterestRate);
    }
    public void showAnnualInterest(int enteredPin) {
        double balance=getBalance(enteredPin);
        if(balance==-1){
            System.out.println("Cannot calculate interest due to invalid PIN.");
            return;
        }
        double intrest = calculateInterest(annualInterestRate);
        System.out.println("Account holder name: " + getAccountHolderName());
        System.out.println("Account Balance: " + balance);
        System.out.println("Interest Rate: " + annualInterestRate + "%");
        System.out.println("Annual Interest: " + intrest);
    }
}