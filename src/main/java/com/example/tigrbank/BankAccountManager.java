package com.example.tigrbank;

import java.util.Scanner;

import org.springframework.stereotype.Service;

@Service
public class BankAccountManager extends IManager {
    private Scanner in;

    public BankAccountManager() {
        in = new Scanner(System.in);
    }
    public void finalize() throws Throwable {
        in.close();
    }

    public void addAccount() {
        System.out.print("Введите наименование: ");
        String name = in.nextLine();
        BankAccount account = new BankAccount(name);
        bankAccountRepository.put(account);
        System.out.println("Счёт " + name + " добавлен! Пополняйте его через операции. Ему присвоен id = " + account.getId());
    }
    public void editAccount() {
        System.out.print("Введите id счёта: "); 
        int id = in.nextInt();
        in.nextLine();
        BankAccount account = bankAccountRepository.get(id);
        if (account == null) {
            System.out.println("Счёт не найден!");
            return;
        }
        System.out.println("Старое наименование: " + account.getName());
        System.out.print("Введите наименование: ");
        String name = in.nextLine();
        account.setName(name);
        bankAccountRepository.put(account);
        System.out.println("Счёт отредактирован!");
    }
    public void deleteAccount() {
        System.out.print("Введите id счёта: ");
        int id = in.nextInt();
        in.nextLine();
        if (bankAccountRepository.remove(id) == null) {
            System.out.println("Счёт не найден!");
        }
        else {
            System.out.println("Счёт удалён!");
        }
    }
    public void showAccount()  {
        System.out.print("Введите id счёта: ");
        int id = in.nextInt();
        in.nextLine();
        BankAccount bankAccount = bankAccountRepository.get(id);
        if (bankAccount == null) {
            System.out.println("Счёт не найден!");
            return;
        }
        System.out.println("Id: " + bankAccount.getId());
        System.out.println("Название: " + bankAccount.getName());
        System.out.println("Баланс: " + bankAccount.getBalance());
    }
}
