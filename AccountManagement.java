package com.smartbank.application;
import java.util.Scanner;
import com.smartbank.accounts.AccountService;
import com.smartbank.accounts.BankAccount;
import com.smartbank.savings.SavingsAccount;
public class AccountManagement {
    static Scanner sc=new Scanner(System.in);
    static BankAccount[] accounts=new BankAccount[10];
    static int count=0;
    public static void main(String[] args){
        System.out.println("===== CREATE ACCOUNT 1 =====");
        System.out.print("Account number (1001): ");
        String number1 = sc.nextLine();
        System.out.print("Holder name (Maryam Saeed): ");
        String name1 = sc.nextLine();
        System.out.print("Gender (Female): ");
        String gender1 = sc.nextLine();
        System.out.print("Opening deposit (10000): ");
        double deposit1 = sc.nextDouble();
        System.out.print("Choose a four-digit PIN: ");
        int pin1 = sc.nextInt();
        System.out.print("Yearly interest rate in % (for example 5): ");
        double rate = sc.nextDouble();
        sc.nextLine();
        BankAccount account1 = new SavingsAccount(number1, name1, gender1, deposit1, pin1, rate);
        accounts[count++]=account1;
        System.out.println();
        System.out.println("===== CREATE ACCOUNT 2 =====");
        System.out.print("Account number (1002): ");
        String number2 = sc.nextLine();
        System.out.print("Holder name (Khaled): ");
        String name2 = sc.nextLine();
        System.out.print("Gender (Male): ");
        String gender2 = sc.nextLine();
        System.out.print("Opening deposit (50000): ");
        double deposit2 = sc.nextDouble();
        System.out.print("Choose a DIFFERENT four-digit PIN: ");
        int pin2 = sc.nextInt();
        while (pin2 == pin1) {
            System.out.print("That PIN is used by Account 1. Choose another: ");
            pin2 = sc.nextInt();
        }
        sc.nextLine();
        BankAccount account2 = new SavingsAccount(number2, name2, gender2, deposit2, pin2, rate);
        accounts[count++]=account2;
        System.out.println();
        System.out.println("===== ACCOUNT Summaries =====");
        System.out.println(account1.getAccountSummary(pin1));
        System.out.println();
        System.out.println(account2.getAccountSummary(pin2));
        System.out.println();

        //testing default modifier
        System.out.println("===== DEFAULT ACCESS (AccountService) =====");
        AccountService accountService=new AccountService();
        accountService.performInternalCheck(account1);

        System.out.println();
        System.out.println("===== Deposit 3500=====");
        account1.deposit(3500, pin1);
        System.out.println();
        System.out.println("===== Withdraw 1500=====");
        account1.withdraw(1500, pin1);
        System.out.println();
        System.out.println("===== Transfer 2000 from Account 1 to Account 2=====");
        account1.transfer(account2, 2000, pin1);
        System.out.println();
        System.out.println("===== Final Balances =====");
        System.out.println(account1.getAccountSummary(pin1));
        System.out.println();
        System.out.println(account2.getAccountSummary(pin2));
        System.out.println();
        System.out.println(account1.getAccountHolderName() + " balance: " + account1.getBalance(pin1));
        System.out.println(account2.getAccountHolderName() + " balance: " + account2.getBalance(pin2));

        System.out.println("===== Mini Statement for Account 1 =====");
        account1.printMiniStatement(pin1);
        System.out.println();
        System.out.println("===== Mini Statement for Account 2 =====");
        account2.printMiniStatement(pin2);
        System.out.println();
        System.out.println("===== PRotected ACCESS (SavingsAccount) =====");
        SavingsAccount savingsAccount=(SavingsAccount)account1;
        savingsAccount.showAnnualInterest(pin1);

        System.out.println();

        System.out.println("==========rejected transactions==========");
        System.out.println("balance before: "+account1.getBalance(pin1)+"and"+account2.getBalance(pin2));
        System.out.println("invalid amounts");
        account1.deposit(-500, pin1);
        account1.withdraw(0, pin1);
        System.out.println("deposit morethan 20000");
        account1.deposit(25000, pin1);
        System.out.println("more than transaction limit");  
        account1.withdraw(15000, pin1);
        account1.transfer(account2, 15000, pin1);
        System.out.println("wrong pin");
        account1.deposit(500, 9999);
        account1.withdraw(500, 9999);
        account1.transfer(account2, 500, 9999);
        System.out.println("insufficient funds (extra test account)");
        BankAccount test = new BankAccount("1003", "Test User", "Male", 150.0, 4321, 0.0);
        test.withdraw(200, 4321);
        test.transfer(account2, 200, 4321);

        System.out.println("balance after: "+account1.getBalance(pin1)+"and"+account2.getBalance(pin2));
        System.out.println("==========Wrong receiver account==========");
        account1.transfer(null, 500, pin1);
        account1.transfer(account1, 500, pin1);
        int choice;
        do{
            System.out.println();
            System.out.println("===== BANGLADESH SMART BANK =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer funds");
            System.out.println("4. Check Balance");
            System.out.println("5. View account summary");
            System.out.println("6. Change PIN");
            System.out.println("7. View mini statement");
            System.out.println("8. Show saving account interest");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch(choice){
                case 1:
                    {
                        System.out.print("Enter account number: ");
                        String accNo = sc.next();
                        BankAccount account = findAccount(accNo);
                        if(account==null){
                            System.out.println("Account not found.");
                            break;
                        }
                        else{
                            System.out.print("Enter pin: ");
                            int enteredPin = sc.nextInt();
                            System.out.print("Enter amount to deposit: ");
                            double amount = sc.nextDouble();
                            account.deposit(amount, enteredPin);
                            break;
                        }

                    }
                case 2:
                    {
                        
                        System.out.print("Enter account number: ");
                        String accNo = sc.next();
                        BankAccount account = findAccount(accNo);
                        if(account==null){
                            System.out.println("Account not found.");
                            break;
                        }
                        else{
                            System.out.print("Enter pin: ");
                            int enteredPin = sc.nextInt();
                            System.out.print("Enter amount to withdraw: ");
                            double amount = sc.nextDouble();
                            account.withdraw(amount, enteredPin);
                            break;
                        }
                    }
                case 3:{
                    System.out.print("Enter your account number: ");
                        String senderAccNo = sc.next();
                        BankAccount senderAccount = findAccount(senderAccNo);
                        if(senderAccount==null){
                            System.out.println("Sender account not found.");
                            break;
                        }
                        else{
                            System.out.print("Enter pin: ");
                            int enteredPin = sc.nextInt();
                            System.out.print("Enter receiver account number: ");
                            String receiverAccNo = sc.next();
                            BankAccount receiverAccount = findAccount(receiverAccNo);
                            if(receiverAccount==null){
                                System.out.println("Receiver account not found.");
                                break;
                            }
                            else{
                                System.out.print("Enter amount to transfer: ");
                                double amount = sc.nextDouble();
                                senderAccount.transfer(receiverAccount, amount, enteredPin);
                                break;
                            }
                        }
                    }
                case 4:
                    {
                        System.out.print("Enter account number: ");
                        String accNo = sc.next();
                        BankAccount account = findAccount(accNo);
                        if(account==null){
                            System.out.println("Account not found.");
                            break;
                        }
                        else{
                            System.out.print("Enter pin: ");
                            int enteredPin = sc.nextInt();
                            double balance = account.getBalance(enteredPin);
                            if(balance!=-1.0){
                                System.out.println("Current balance: " + balance);
                            }
                            break;
                        }
                    }
                case 5:
                    {
                        System.out.print("Enter account number: ");
                        String accNo = sc.next();
                        BankAccount account = findAccount(accNo);
                        if(account==null){
                            System.out.println("Account not found.");
                            break;
                        }
                        else{
                            System.out.print("Enter pin: ");
                            int enteredPin = sc.nextInt();
                            String details = account.getAccountSummary(enteredPin);
                            if(details!=null){
                                System.out.println(details);
                            }
                            break;
                        }
                    }
                case 6:
                    {
                        System.out.print("Enter account number: ");
                        String accNo = sc.next();
                        BankAccount account = findAccount(accNo);
                        if(account==null){
                            System.out.println("Account not found.");
                            break;
                        }
                        else{
                            System.out.print("Enter old pin: ");
                            int oldPin = sc.nextInt();
                            System.out.print("Enter new pin: ");
                            int newPin = sc.nextInt();
                            account.changePin(oldPin, newPin);
                            break;
                        }
                    }
                case 7:
                    {
                        System.out.print("Enter account number: ");
                        String accNo = sc.next();
                        BankAccount account = findAccount(accNo);
                        if(account==null){
                            System.out.println("Account not found.");
                            break;
                        }
                        else{
                            System.out.print("Enter pin: ");
                            int enteredPin = sc.nextInt();
                            account.printMiniStatement(enteredPin);
                            break;
                        }
                    }
                case 8:
                    {
                        System.out.print("Enter account number: ");
                        String accNo = sc.next();
                        BankAccount account = findAccount(accNo);
                        if(account==null){
                            System.out.println("Account not found.");
                            break;
                        }
                        else{
                            if(account instanceof SavingsAccount){
                                System.out.print("Enter pin: ");
                                int enteredPin = sc.nextInt();
                                ((SavingsAccount)account).showAnnualInterest(enteredPin);
                            }else{
                                System.out.println("This account is not a savings account.");
                            }
                            break;
                        }
                    }
                case 0:
                    {
                        System.out.println("Exiting the application.");
                        break;
                    }
            }
        } while (choice != 0);

    }
    static BankAccount findAccount(String number){
        for(int i=0; i<count; i++){
            if(accounts[i].getAccountNumber().equals(number)){
                return accounts[i];
            }
        }return null;
    }

}