package com.jmk.ws;

import java.util.Date;

public class Account {
    private String accountNumber;
    private double balance;
    private Date openingDate;

   
    public Account() {
        
    }
    public Account(String accountNumber, double balance, Date openingDate) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.openingDate = openingDate;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public double getBalance() {
        return balance;
    }
    public Date getOpeningDate() {
        return openingDate;
    }
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }
    public void setOpeningDate(Date openingDate) {
        this.openingDate = openingDate;
    }

   

}
