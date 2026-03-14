package com.example.tigrbank;

public class OperationManagerCreator extends ManagerCreator {
    @Override
    public IManager createManager() {
        return new OperationManager();
    }
}
