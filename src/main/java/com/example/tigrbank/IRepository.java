package com.example.tigrbank;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public abstract class IRepository<T> {
    Map<Integer, T> repository;

    public IRepository() {
        repository = new HashMap<>();
    }

    public T get(int id) {
        return repository.get(id);
    }
    public void put(int key, T value) {
        repository.put(key, value);
    }
    public T remove(int id) {
        return repository.remove(id);
    }
    public ArrayList<T> getAll() {
        ArrayList<T> array = new ArrayList<>();
        for (T value : repository.values()) {
            array.add(value);
        }
        return array;
    }
}
