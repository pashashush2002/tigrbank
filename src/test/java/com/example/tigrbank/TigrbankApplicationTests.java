package com.example.tigrbank;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TigrbankApplicationTests {

	@Test
	void TestBankAccountRepository() {
		BankAccount bankAccount = new BankAccount("null");
		BankAccountRepository bankAccountRepository = new BankAccountRepository();

		bankAccountRepository.put(bankAccount);
		assertEquals(bankAccount, bankAccountRepository.get(bankAccount.getId()));
	}
	@Test
	void TestCategoryRepository() {
		Category category = new Category(Type.Expense, "Покупка");
		CategoryRepository categoryRepository = new CategoryRepository();

		categoryRepository.put(category);
		assertEquals(category, categoryRepository.get(category.getId()));
	}
	@Test
	void TestOperationRepository() {
		Operation operation = new Operation(Type.Expense, 0, 50000.55, LocalDate.now(), "Тигрбанк", 0);
		OperationRepository operationRepository = new OperationRepository();

		operationRepository.put(operation);
		assertEquals(operation, operationRepository.get(operation.getId()));
	}
}
