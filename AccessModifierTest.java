package com.smartbank.application;

import com.smartbank.accounts.BankAccount;

/*
 * AccessModifierTest.java
 *
 * This class is in com.smartbank.application. That is a DIFFERENT package
 * from BankAccount (com.smartbank.accounts), and it is NOT a subclass of
 * BankAccount. So it can only use the "public" members.
 *
 * Part A shows what IS allowed (public members).
 * Part B shows what is FORBIDDEN. Those lines are commented out so the
 * project still compiles. To see a compilation error: remove the // in
 * front of ONE line, compile, take a screenshot, then put the // back.
 */
public class AccessModifierTest {

    public static void main(String[] args) {

        // Constructor order in this project: number, name, gender,
        // starting deposit, pin, interest rate
        BankAccount account = new BankAccount("9001", "Demo User", "Female", 1000.0, 1234, 5.0);

        // ==============================================================
        // PART A: ALLOWED (public members only)
        // ==============================================================
        System.out.println("---- Part A: allowed access ----");
        System.out.println(account.getAccountHolderName());     // public
        System.out.println(account.getBalance(1234));           // public, needs the PIN
        account.deposit(500.0, 1234);                           // public, needs the PIN
        System.out.println(account.getAccountSummary(1234));    // public, PIN is not shown

        // ==============================================================
        // PART B: FORBIDDEN (remove the // from ONE line at a time)
        // ==============================================================

        // ----- private fields -----

        // TEST 1: private field "balance"
        // System.out.println(account.balance);
        //   error: balance has private access in BankAccount

        // TEST 2: changing the balance directly
        // account.balance = 999999.0;
        //   error: balance has private access in BankAccount

        // TEST 3: private field "pin"
        // System.out.println(account.pin);
        //   error: pin has private access in BankAccount

        // TEST 4: private field "transactionLimit"
        // System.out.println(account.transactionLimit);
        //   error: transactionLimit has private access in BankAccount

        // TEST 5: private field "accountNumber"
        // System.out.println(account.accountNumber);
        //   error: accountNumber has private access in BankAccount

        // TEST 6: private field "transactionHistory"
        // System.out.println(account.transactionHistory);
        //   error: transactionHistory has private access in BankAccount

        // ----- private method -----

        // TEST 7: private helper method "authenticate"
        // account.authenticate(1234);
        //   error: authenticate(int) has private access in BankAccount

        // ----- protected members (we are NOT a subclass) -----

        // TEST 8: protected field "annualInterestRate"
        // System.out.println(account.annualInterestRate);
        //   error: annualInterestRate has protected access in BankAccount

        // TEST 9: protected method "calculateInterest"
        // System.out.println(account.calculateInterest(5.0));
        //   error: calculateInterest(double) has protected access in BankAccount

        // ----- default (package-private) method -----

        // TEST 10: default method "internalCheck"
        // account.internalCheck();
        //   error: internalCheck() is not public in BankAccount;
        //          cannot be accessed from outside package

        // ----- private helper method -----

        // TEST 11: helper method "addRecord"
        // account.addRecord("Deposit", 1000000.0, null);
        //   error: addRecord(String,double,String) has private access in BankAccount
    }
}