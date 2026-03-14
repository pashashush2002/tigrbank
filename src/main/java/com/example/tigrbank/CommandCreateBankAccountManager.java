package com.example.tigrbank;

public class CommandCreateBankAccountManager extends Command {
    @Override
    public ManagerCreator create() {
        return new BankAccountManagerCreator();
    }
}
