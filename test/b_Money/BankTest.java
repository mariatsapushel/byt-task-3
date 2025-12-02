package b_Money;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class BankTest {
	Currency SEK, DKK;
	Bank SweBank, Nordea, DanskeBank;
	
	@Before
	public void setUp() throws Exception {
		DKK = new Currency("DKK", 0.20);
		SEK = new Currency("SEK", 0.15);
		SweBank = new Bank("SweBank", SEK);
		Nordea = new Bank("Nordea", SEK);
		DanskeBank = new Bank("DanskeBank", DKK);
		SweBank.openAccount("Ulrika");
		SweBank.openAccount("Bob");
		Nordea.openAccount("Bob");
		DanskeBank.openAccount("Gertrud");
	}

	@Test
	public void testGetName() {
		assertEquals("SweBank", SweBank.getName());
		assertEquals("Nordea", Nordea.getName());
		assertEquals("DanskeBank", DanskeBank.getName());
	}

	@Test
	public void testGetCurrency() {
		assertEquals(SEK, SweBank.getCurrency());
		assertEquals(SEK, Nordea.getCurrency());
		assertEquals(DKK, DanskeBank.getCurrency());
	}

	@Test
	public void testOpenAccount() throws AccountExistsException, AccountDoesNotExistException {
		Nordea.openAccount("Alice");
		assertThrows(AccountExistsException.class, () -> {
			Nordea.openAccount("Alice");
		});
	}

	@Test
	public void testDeposit() throws AccountDoesNotExistException {
		SweBank.deposit("Ulrika", new Money(10000, SEK));
		// deposit() throws if account *exists*
		assertEquals(10000, SweBank.getBalance("Ulrika").intValue());
	}

	@Test
	public void testWithdraw() throws AccountDoesNotExistException {
		SweBank.deposit("Bob", new Money(20000, SEK));
		SweBank.withdraw("Bob", new Money(5000, SEK));
		// calls account.deposit(), not account.withdraw(), so this test will fail
		assertEquals(15000, SweBank.getBalance("Bob").intValue());

	}
	
	@Test
	public void testGetBalance() throws AccountDoesNotExistException {
		SweBank.deposit("Ulrika", new Money(10000, SEK));
		assertEquals(10000, SweBank.getBalance("Ulrika").intValue());
	}
	
	@Test
	public void testTransfer() throws AccountDoesNotExistException {
		SweBank.deposit("Ulrika", new Money(20000, SEK));
		SweBank.transfer("Ulrika", Nordea, "Bob", new Money(5000, SEK));
		assertEquals(15000, SweBank.getBalance("Ulrika").intValue());
		assertEquals(5000, Nordea.getBalance("Bob").intValue());
	}
	
	@Test
	public void testTimedPayment() throws AccountDoesNotExistException {
		SweBank.deposit("Bob", new Money(10000, SEK));

		SweBank.addTimedPayment(
				"Bob", "rent", 2, 1,
				new Money(5000, SEK),
				Nordea, "Bob"
		);

		// tick 1: next=1 → executes payment
		SweBank.tick();

		// Bob → Nordea Bob: -50 SEK
		assertEquals(5000, SweBank.getBalance("Bob").intValue());
		assertEquals(5000, Nordea.getBalance("Bob").intValue());

		// tick 2: interval=2 → no payment
		SweBank.tick();

		assertEquals(5000, SweBank.getBalance("Bob").intValue());
		assertEquals(5000, Nordea.getBalance("Bob").intValue());

		// tick 3: payment executes again
		SweBank.tick();

		assertEquals(0, SweBank.getBalance("Bob").intValue());
		assertEquals(10000, Nordea.getBalance("Bob").intValue());
	}
}
