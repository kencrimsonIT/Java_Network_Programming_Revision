package Test_2.Task_2;

import java.io.Serializable;
import java.time.LocalDate;

public class Transaction implements Serializable {
    private int accountNumber;
    private String action;
    private LocalDate transactionDate;
    private int amount;

    public Transaction() {
    }

    public Transaction(int accountNumber, LocalDate transactionDate, String action, int amount) {
        this.accountNumber = accountNumber;
        this.transactionDate = transactionDate;
        this.action = action;
        this.amount = amount;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDate transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return accountNumber + " | " + action + " | " + transactionDate + " | " + amount;
    }
}
