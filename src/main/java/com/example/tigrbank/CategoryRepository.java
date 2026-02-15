package com.example.tigrbank;

public class CategoryRepository extends IRepository<Category> {
    public void put(Category category) {
        super.put(category.getId(), category);
    }
}
