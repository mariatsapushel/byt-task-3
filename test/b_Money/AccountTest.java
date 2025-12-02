package b_Money;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class AccountTest {
	Currency SEK, DKK;
	Bank Nordea;
	Bank DanskeBank;
	Bank SweBank;
	Account testAccount;
	
	@Before
	public void setUp() throws Exception {
		SEK = new Currency("SEK", 0.15);
		SweBank = new Bank("SweBank", SEK);
		SweBank.openAccount("Alice");
		testAccount = new Account("Hans", SEK);
		testAccount.deposit(new Money(10000000, SEK));

		SweBank.deposit("Alice", new Money(1000000, SEK));
	}
	
	@Test
	public void testAddRemoveTimedPayment() {
		testAccount.addTimedPayment("rent", 2, 1, new Money(5000, SEK), SweBank, "Mike");
		assertTrue(testAccount.timedPaymentExists("rent"));
		testAccount.removeTimedPayment("rent");
		assertFalse(testAccount.timedPaymentExists("rent"));
	}
	
	@Test
	public void testTimedPayment() throws AccountDoesNotExistException {
		testAccount.addTimedPayment("rent", 2, 1, new Money(5000, SEK), SweBank, "Alice");
		testAccount.tick();
		assertEquals((Integer) 9995000, testAccount.getBalance().getAmount());
		assertEquals(1005000, SweBank.getBalance("Alice").intValue());
	}

	@Test
	public void testAddWithdraw() {
		testAccount.deposit(new Money(10000, SEK));
		assertEquals((Integer) 10010000, testAccount.getBalance().getAmount());
		testAccount.withdraw(new Money(5000, SEK));
		assertEquals((Integer) 10005000, testAccount.getBalance().getAmount());
	}
	
	@Test
	public void testGetBalance() {
		Money balance = testAccount.getBalance();
		assertEquals((Integer) 10000000, balance.getAmount());
		assertEquals(SEK, balance.getCurrency());
	}
}
