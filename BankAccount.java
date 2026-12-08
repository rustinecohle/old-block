package com.smartbank.accounts;

public class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private String gender;
    private double balance;
    private double transactionLimit;
    private int pin;
    protected double annualInterestRate;
    private boolean active;

    private TransactionRecord[] transactionHistory=new TransactionRecord[5];
    private int count=0;

    public BankAccount(String accountNumber, String accountHolderName, String gender, double startingDeposit, int pin, double annualInterestRate) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.gender = gender;
        // this.balance = startingDeposit;
        // this.transactionLimit = transactionLimit;
        this.pin = pin;
        this.active=true;
        if(this.accountNumber.isEmpty()){
            System.out.println("Account number cannot be empty.");
            this.active=false;
        }
        //PIN policy: if the PIN is not 4 digits, or the account number or holder name is blank,
        //the account is still created but marked inactive, so every operation on it is refused
        if(this.accountHolderName==null || this.accountHolderName.trim().isEmpty()){
            System.out.println("Account holder name cannot be empty.");
            this.active=false;
        }
        this.annualInterestRate = annualInterestRate;
        if(startingDeposit>=100.00){
            // System.out.println("Starting deposit cannot be negative.");
            // this.active=false;
            this.balance=startingDeposit;
        }else{this.balance=0.00;
            System.out.println("Starting deposit must be at least 100. Setting balance to 0.00");
        }
        if(!isValidPin(pin)){
            System.out.println("Invalid PIN. PIN must be a 4-digit number.");
            this.active=false;
        }
        if(this.gender.equalsIgnoreCase("female")){
            this.transactionLimit=5000.0;

        }else {
            this.transactionLimit=4500.0;
        }
    }
    private boolean isValidPin(int enteredPin) {
        // return this.pin == enteredPin;
        return enteredPin>=1000 && enteredPin<=9999;
    }
    private boolean authenticate(int enteredPin){
        if(!active){
            System.out.println("Account is inactive. Cannot perform operations.");
            return false;
        }
        if(enteredPin!=pin){
            System.out.println("Invalid PIN. Access denied.");
            return false;
        }
        return true;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public String getAccountHolderName() {
        return accountHolderName;
    }
    public void changePin(int oldPin, int newPin) {
        if (authenticate(oldPin) && isValidPin(newPin)) {
            pin = newPin;
            System.out.println("PIN changed successfully.");
        } else {
            System.out.println("Invalid old PIN or new PIN.");
        }
    }
    public String getAccountSummary(int enteredPin) {
        if (authenticate(enteredPin)) {
            return "Account Number: " + accountNumber
                    + "\nAccount Holder: " + accountHolderName
                    + "\nGender: " + gender
                    + "\nBalance: " + balance
                    + "\nTransaction Limit: " + transactionLimit
                    + "\nAnnual Interest Rate: " + annualInterestRate;
        }
        return null;
    }public double getBalance(int enteredPin) {
        if (authenticate(enteredPin)) {
            return balance;
        }
        return -1.0; // Indicate an error
    }
    public void deposit(double amount, int enteredPin){
        if(!authenticate(enteredPin)){
            return;
        }
        if(amount<=0){
            System.out.println("Deposit amount must be positive.");
            return;
        }if(amount>20000.0){
            System.out.println("Deposit amount exceeds the maximum limit of 20000.00.");
            return;
        }
        balance+=amount;
        addRecord("Deposit", amount, null);
        System.out.println("Deposit successful. New balance: " + balance);
    }
    public void withdraw(double amount, int enteredPin){
        if(!authenticate(enteredPin)){
            return;
        }
        if(amount<=0){
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if(amount>transactionLimit){
            System.out.println("Withdrawal amount exceeds the transaction limit of " + transactionLimit);
            return;
        }
        if(amount>balance){
            System.out.println("Insufficient balance for withdrawal.");
            return;
        }
        balance-=amount;
        addRecord("Withdrawal", amount, null);
        System.out.println("Withdrawal successful. New balance: " + balance);
    }
    public void transfer(BankAccount receiver, double amount, int enteredPin){
        if(!authenticate(enteredPin)){
            return;
        }
        if(receiver==null){
            System.out.println("Receiver account cannot be null.");
            return;
        }
        if(receiver==this){
            System.out.println("Cannot transfer to the same account.");
            return;
        }
        if(amount<=0){
            System.out.println("Transfer amount must be positive.");
            return;
        }
        if(amount>transactionLimit){
            System.out.println("Transfer amount exceeds the transaction limit of " + transactionLimit);
            return;
        }
        if(amount>balance){
            System.out.println("Insufficient balance for transfer.");
            return;
        }
        balance-=amount;
        receiver.balance+=amount;
        this.addRecord("Transfer Out", amount, receiver.getAccountNumber());
        receiver.addRecord("Transfer In", amount, this.getAccountNumber());
        System.out.println("Transfer successful. New balance: " + balance);
    }
    public void printMiniStatement(int enteredPin){
        if(!authenticate(enteredPin)){
            return;
        }
        System.out.println("Mini Statement for Account: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Current Balance: " + balance);
        if(count==0){
            System.out.println("No transactions available.");
            return;
        }else {
            for(int i=0; i<count; i++){
                // TransactionRecord record=transactionHistory[i];
                System.out.println(transactionHistory[i]);
            }
        }
    }
    protected double calculateInterest(double rate) {
        return balance * (rate / 100);
    }
    void internalCheck() {
        System.out.println("Performing internal checks for account: " + accountNumber);
    }
    private void addRecord(String type , double amount, String otherAccount){
        // if (count < transactionHistory.length) {
        //     transactionHistory[count] = new TransactionRecord(type, amount, balance, otherAccount);
        //     count++;
        // }
        TransactionRecord record = new TransactionRecord(type, amount, balance, otherAccount);
        if(count==transactionHistory.length){
            for(int i=1; i<transactionHistory.length; i++){
                transactionHistory[i-1]=transactionHistory[i];
            }
            count--;

        }
        transactionHistory[count]=record;
        count++;

    }
    

}