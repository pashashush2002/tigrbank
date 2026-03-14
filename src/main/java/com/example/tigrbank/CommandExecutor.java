package com.example.tigrbank;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class CommandExecutor {
    Map<ManagerTypes, Command> commandMap;
    
    CommandExecutor() {
        commandMap = new HashMap<>();
        commandMap.put(ManagerTypes.BankAccount, new CommandCreateBankAccountManager());
        commandMap.put(ManagerTypes.Category, new CommandCreateCategoryManager());
        commandMap.put(ManagerTypes.Operation, new CommandCreateOperationManager());
    }

    public IManager getManager(ManagerTypes type) {
        return commandMap.get(type).create().createManager();
    }
}
