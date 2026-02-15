package com.example.tigrbank;

public abstract class IManager {
    protected static BankAccountRepository bankAccountRepository;
    protected static CategoryRepository categoryRepository;
    protected static OperationRepository operationRepository;

    public IManager() {
        bankAccountRepository = new BankAccountRepository();
        categoryRepository = new CategoryRepository();
        operationRepository = new OperationRepository();
    }
}
