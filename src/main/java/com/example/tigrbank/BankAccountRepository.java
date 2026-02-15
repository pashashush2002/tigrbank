package com.example.tigrbank;

public class BankAccountRepository extends IRepository<BankAccount> {
    public void put(BankAccount account) {
        super.put(account.getId(), account);
    }
}
