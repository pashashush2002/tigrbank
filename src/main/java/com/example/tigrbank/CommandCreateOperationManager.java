package com.example.tigrbank;

public class CommandCreateOperationManager extends Command {
    @Override
    public ManagerCreator create() {
        return new OperationManagerCreator();
    }
}
