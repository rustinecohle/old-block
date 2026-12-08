package com.smartbank.accounts;
public class TransactionRecord {
    private final String type;
    private final double amoount;
    private final double balanceAfterTransaction;
    private final String otherAccount;
    public TransactionRecord(String type, double amount, double balanceAfterTransaction, String otherAccount) {
        this.type = type;
        this.amoount = amount;
        this.balanceAfterTransaction = balanceAfterTransaction;
        this.otherAccount = otherAccount;
    }
    public String toString() {
        return "TransactionRecord{" +
                "type='" + type + '\'' +
                ", amount=" + amoount +
                ", balanceAfterTransaction=" + balanceAfterTransaction +
                ", otherAccount='" + otherAccount + '\'' +
                '}';
    }
}
