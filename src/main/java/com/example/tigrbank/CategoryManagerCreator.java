package com.example.tigrbank;

public class CategoryManagerCreator extends ManagerCreator {
    @Override
    public IManager createManager() {
        return new CategoryManager();
    }
}
