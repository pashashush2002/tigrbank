package com.example.tigrbank;

import java.util.Scanner;

import org.springframework.stereotype.Service;

@Service
public class CategoryManager extends IManager {
    private Scanner in;

    public CategoryManager() {
        in = new Scanner(System.in);
    }
    public void finalize() throws Throwable {
        in.close();
    }

    public void addCategory() {
        System.out.print("Введите тип (доход или расход) в нижнем регистре: ");
        String type_name = in.nextLine();
        while(!((type_name.equals("доход")) || (type_name.equals("расход")))) {
            System.out.println("Неверный ввод. Повторите.");
            System.out.print("Введите тип (доход или расход) в нижнем регистре: ");
            type_name = in.nextLine();
        }
        Type type;
        if (type_name.equals("доход")) {
            type = Type.Income;
        }
        else {
            type = Type.Expense;
        }
        System.out.print("Введите наименование: ");
        String name = in.nextLine();
        Category category = new Category(type, name);
        categoryRepository.put(category);
        System.out.println("Категория добавлена! Ей присвоен id = " + category.getId());
    }
    public void editCategory() {
        System.out.print("Введите id категории: ");
        int id = in.nextInt();
        in.nextLine();
        Category category = categoryRepository.get(id);
        if (category == null) {
            System.out.println("Категория не найдена!");
            return;
        }
        System.out.println("Старое наименование: " + category.getName());
        if(in.hasNextLine()) {
            in.nextLine();
        }
        System.out.print("Введите тип (доход или расход) в нижнем регистре: ");
        String type_name = in.nextLine();
        while((type_name.equals("доход")) && (type_name.equals("расход"))) {
            System.out.println("Неверный ввод. Повторите.");
            System.out.print("Введите тип (доход или расход) в нижнем регистре: ");
            type_name = in.nextLine();
        }
        Type type;
        if (type_name.equals("доход")) {
            type = Type.Income;
        }
        else {
            type = Type.Expense;
        }
        System.out.println("Введите наименование: ");
        String name = in.nextLine();
        category.setName(name);
        category.setType(type);
        categoryRepository.put(category);
        System.out.println("Категория отредактирована!");
    }
    public void deleteCategory() {
        System.out.print("Введите id категории: ");
        int id = in.nextInt();
        in.nextLine();
        if (categoryRepository.remove(id) == null) {
            System.out.println("Категория не найдена!");
        }
        else {
            System.out.println("Категория удалена!");
        }
    }
    public void showCategory() {
        System.out.print("Введите id категории: ");
        int id = in.nextInt();
        in.nextLine();
        Category category = categoryRepository.get(id);
        if (category == null) {
            System.out.println("Категория не найдена!");
            return;
        }
        System.out.println("Id: " + category.getId());
        System.out.println("Название: " + category.getName());
        if (category.getType() == Type.Income) {
            System.out.println("Категория: доход");
        }
        else {
            System.out.println("Категория: расход");
        }
    }
}
