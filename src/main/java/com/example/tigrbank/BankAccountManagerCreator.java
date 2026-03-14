package com.example.tigrbank;

public class BankAccountManagerCreator extends ManagerCreator {
    @Override
    public IManager createManager() {
        return new BankAccountManager();
    }
}
