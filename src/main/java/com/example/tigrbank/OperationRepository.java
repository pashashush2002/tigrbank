package com.example.tigrbank;

public class OperationRepository  extends IRepository<Operation> {
    public void put(Operation operation) {
        super.put(operation.getId(), operation);
    }
}