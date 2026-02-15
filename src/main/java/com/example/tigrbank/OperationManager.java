package com.example.tigrbank;

import java.time.LocalDate;
import java.util.Scanner;

import org.springframework.stereotype.Service;

@Service
public class OperationManager extends IManager {
    private Scanner in;

    public OperationManager() {  
        in = new Scanner(System.in);
    }
    public void finalize() throws Throwable {
        in.close();
    }

    public void addOperation() {
        System.out.print("Введите id счёта: ");
        int accountId = in.nextInt();
        in.nextLine();
        BankAccount bankAccount = bankAccountRepository.get(accountId);
        if (bankAccount == null) {
            System.out.println("Счёт не найден!");
            return;
        }
        LocalDate date = LocalDate.now();
        System.out.print("Введите id категории: ");
        int categoryId = in.nextInt();
        in.nextLine();
        Category category = categoryRepository.get(categoryId);
        if (category == null) {
            System.out.println("Категория не найдена!");
            return;
        }
        Type type = category.getType();
        System.out.print("Введите сумму: ");
        double amount = in.nextDouble();
        in.nextLine();
        while ((amount < 0) && (type == Type.Income) || ((amount > 0) && (type == Type.Expense)) || (bankAccount.getBalance() + amount < 0)) {
            System.out.print("Сумма не соответствует выбранному типу категории или превышает имеющуюся сумму (баланс " + bankAccount.getBalance() +
            "). Повторите ввод баланса: ");
            amount = in.nextDouble();
            in.nextLine();
        }
        bankAccount.setBalance(bankAccount.getBalance() + amount);
        System.out.print("Хотите ввести описание? (y/n): ");
        String y = in.nextLine();
        Operation operation;
        if (y.equals("y")) {
            System.out.print("Введите описание: ");
            String description = in.nextLine();
            operation = new Operation(type, accountId, amount, date, description, categoryId);
        }
        else {
            operation = new Operation(type, accountId, amount, date, categoryId);
        }
        operationRepository.put(operation);
        System.out.println("Операция добавлена! Ей присвоен id = " + operation.getId());
    }
    public void editOperation() {
        System.out.print("Введите id операции: ");
        int operationId = in.nextInt();
        in.nextLine();
        Operation operation = operationRepository.get(operationId);
        if (operation == null) {
            System.out.println("Операция не найдена!");
            return;
        }
        System.out.print("Введите id счёта: ");
        int accountId = in.nextInt();
        in.nextLine();
        BankAccount bankAccount = bankAccountRepository.get(accountId);
        if (bankAccount == null) {
            System.out.println("Счёт не найден!");
            return;
        }
        LocalDate date = LocalDate.now();
        System.out.print("Введите id категории: ");
        int categoryId = in.nextInt();
        in.nextLine();
        Category category = categoryRepository.get(categoryId);
        if (category == null) {
            System.out.println("Категория не найдена!");
            return;
        }
        Type type = category.getType();
        System.out.print("Введите сумму: ");
        double amount = in.nextDouble();
        in.nextLine();
        while ((amount < 0) && (type == Type.Income) || ((amount > 0) && (type == Type.Expense)) || (bankAccount.getBalance() + amount < 0)) {
            System.out.print("Сумма не соответствует выбранному типу категории или превышает имеющуюся сумму (баланс " + bankAccount.getBalance() +
            "). Повторите ввод баланса: ");
            amount = in.nextDouble();
            in.nextLine();
        }
        System.out.print("Хотите ввести описание? (y/n): ");
        String y = in.nextLine();
        if (y.equals("y")) {
            System.out.print("Введите описание: ");
            String description = in.nextLine();
            operation.setDescription(description);
        }
        operation.setType(type);
        operation.setBankAccountId(accountId);
        operation.setAmount(amount);
        operation.setDate(date);
        operation.setCategoryId(categoryId);
        operationRepository.put(operation);
        System.out.println("Операция отредактирована!");
    }
    public void deleteOperation() {
        System.out.print("Введите id операции :");
        int id = in.nextInt();
        in.nextLine();
        if (operationRepository.remove(id) == null) {
            System.out.println("Операция не найдена!");
        }
        else {
            System.out.println("Операция удалена!");
        }
    }
    public void showOperation() {
        System.out.print("Введите id операции :");
        int id = in.nextInt();
        in.nextLine();
        Operation operation = operationRepository.get(id);
        if (operation == null) {
            System.out.println("Операция не найдена!");
            return;
        }
        System.out.println("Id: " + operation.getId());
        if (operation.getType() == Type.Expense) {
            System.out.println("Категория: доход");
        }
        else {
            System.out.println("Категория: расход");
        }
        System.out.println("Id счёта: " + operation.getBankAccountId());
        System.out.println("Сумма операции: " + operation.getAmount());
        System.out.println("Дата: " + operation.getDate());
        if (operation.getDescription() != null) {
            System.out.println("Описание: " + operation.getDescription());
        }
        System.out.println("Id категории: " + operation.getCategoryId());
    }
}
