package com.example.tigrbank;

public class CommandCreateCategoryManager extends Command {
    @Override
    public ManagerCreator create() {
        return new CategoryManagerCreator();
    }
}
