package com.example.tigrbank;

public class Category {
    private static int counter = 0;
    private int id;
    private Type type;
    private String name;

    Category(Type type, String name) {
        id = counter++;
        this.type = type;
        this.name = name;
    }

    int getId() {
        return id;
    }
    Type getType() {
        return type;
    }
    void setType(Type type) {
        this.type = type;
    }
    String getName() {
        return name;
    }
    void setName(String name) {
        this.name = name;
    }
}
