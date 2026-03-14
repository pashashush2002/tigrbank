package com.example.tigrbank;

import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class TigrbankApplication {

	public static void main(String[] args) {
		try(ConfigurableApplicationContext context = SpringApplication.run(TigrbankApplication.class, args)) {
			CommandExecutor commandExecutor = context.getBean(CommandExecutor.class);
			IManager manager1 = commandExecutor.getManager(ManagerTypes.BankAccount);
			IManager manager2 = commandExecutor.getManager(ManagerTypes.Category);
			IManager manager3 = commandExecutor.getManager(ManagerTypes.Operation);
			BankAccountManager bankAccountManager = (BankAccountManager)manager1;
			CategoryManager categoryManager = (CategoryManager)manager2;
			OperationManager operationManager = (OperationManager)manager3;
			int dialog, dialog2;
			Scanner in = new Scanner(System.in);
			do {
				System.out.println("1. Работа со счетами");
				System.out.println("2. Работа с категориями");
				System.out.println("3. Работа с операциями");
				System.out.println("4. Выход");
				System.out.print("Введите выбор: ");
				dialog = in.nextInt();
				in.nextLine();
				switch (dialog) {
					case 1:
						do { 
							System.out.println("1. Добавить счёт");
							System.out.println("2. Отредактировать счёт");
							System.out.println("3. Удалить счёт");
							System.out.println("4. Отобразить данные счёта");
							System.out.println("5. Выход");
							System.out.print("Введите выбор: ");
							dialog2 = in.nextInt();
							in.nextLine();
							switch (dialog2) {
							case 1:
								bankAccountManager.addAccount();
								break;
							case 2:
								bankAccountManager.editAccount();
								break;
							case 3:
								bankAccountManager.deleteAccount();
								break;
							case 4:
								bankAccountManager.showAccount();
								break;
							case 5:
								break;
							default:
								System.out.println("Неверный ввод. Повторите");
						}
						} while (dialog2 != 5);
						break;
					case 2:
						do { 
							System.out.println("1. Добавить категорию");
							System.out.println("2. Отредактировать категорию");
							System.out.println("3. Удалить категорию");
							System.out.println("4. Отобразить данные категории");
							System.out.println("5. Выход");
							System.out.print("Введите выбор: ");
							dialog2 = in.nextInt();
							in.nextLine();
							switch (dialog2) {
							case 1:
								categoryManager.addCategory();
								break;
							case 2:
								categoryManager.editCategory();
								break;
							case 3:
								categoryManager.deleteCategory();
								break;
							case 4:
								categoryManager.showCategory();
								break;
							case 5:
								break;
							default:
								System.out.println("Неверный ввод. Повторите");
						}
						} while (dialog2 != 5);
						break;
					case 3:
						do { 
							System.out.println("1. Добавить операцию");
							System.out.println("2. Отредактировать операцию");
							System.out.println("3. Удалить операцию");
							System.out.println("4. Отобразить данные операции");
							System.out.println("5. Выход");
							System.out.print("Введите выбор: ");
							dialog2 = in.nextInt();
							in.nextLine();
							switch (dialog2) {
							case 1:
								operationManager.addOperation();
								break;
							case 2:
								operationManager.editOperation();
								break;
							case 3:
								operationManager.deleteOperation();
								break;
							case 4:
								operationManager.showOperation();
								break;
							case 5:
								break;
							default:
								System.out.println("Неверный ввод. Повторите");
						}
						} while (dialog2 != 5);
						break;
					case 4:
						break;
					default:
						System.out.println("Неверный ввод. Повторите");
				}
			} while (dialog != 4);
			in.close();
		}
	}
}
