package service;

import entities.Account;

public class AccountService {

    private Account account;

    public AccountService() {
    }

    public AccountService(Account account) {
        this.account = account;
    }

    public void allowWithdraw(Account acc, double amount) {
        if (acc.getBalance() <= 0) {
            System.out.println("You don't have enough funds.");
        }
        if (amount > acc.getWithdrawLimit()) {
            System.out.println("Amount is greater than withdraw limit.");
        }
        else
            acc.withdraw(amount);
    }



}
