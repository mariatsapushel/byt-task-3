package b_Money;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class MoneyTest {
	Currency SEK, DKK, NOK, EUR;
	Money SEK100, EUR10, SEK200, EUR20, SEK0, EUR0, SEKn100;
	
	@Before
	public void setUp() throws Exception {
		SEK = new Currency("SEK", 0.15);
		DKK = new Currency("DKK", 0.20);
		EUR = new Currency("EUR", 1.5);
		SEK100 = new Money(10000, SEK);
		EUR10 = new Money(1000, EUR);
		SEK200 = new Money(20000, SEK);
		EUR20 = new Money(2000, EUR);
		SEK0 = new Money(0, SEK);
		EUR0 = new Money(0, EUR);
		SEKn100 = new Money(-10000, SEK);
	}

	@Test
	public void testGetAmount() {
		// Ensure Money stores the correct amount
		assertEquals((Integer)10000, SEK100.getAmount());
		assertEquals((Integer)1000, EUR10.getAmount());
		assertEquals((Integer)20000, SEK200.getAmount());
		assertEquals((Integer)2000, EUR20.getAmount());
		assertEquals((Integer)0, SEK0.getAmount());
		assertEquals((Integer)0, EUR0.getAmount());
		assertEquals((Integer)(-10000), SEKn100.getAmount());
	}

	@Test
	public void testGetCurrency() {
		// Ensure Money returns the currect Currency object
		assertEquals(SEK, SEK100.getCurrency());
		assertEquals(EUR, EUR10.getCurrency());
		assertEquals(SEK, SEK200.getCurrency());
		assertEquals(EUR, EUR20.getCurrency());
		assertEquals(SEK, SEK0.getCurrency());
		assertEquals(EUR, EUR0.getCurrency());
		assertEquals(SEK, SEKn100.getCurrency());
	}

	@Test
	public void testToString() {
		// Ensure Money is represented correctly
		assertEquals("100,00 SEK", SEK100.toString());
		assertEquals("10,00 EUR", EUR10.toString());
	}

	@Test
	public void testGlobalValue() {
		// Ensure Money is concerted correctly using currency rate
		assertEquals(1500, SEK100.universalValue(), 0.01);
		assertEquals(1500, EUR10.universalValue(), 0.01);
	}

	@Test
	public void testEqualsMoney() {
		// Ensure Money values in different currencies are equal
		Money anotherSEK100 = new Money(10000, SEK);
		Money converted = new Money(1000, EUR);
		assertTrue(SEK100.equals(anotherSEK100));
		assertTrue(SEK100.equals(converted));
	}

	@Test
	public void testAdd() {
		// Ensure adding Money correctly converts currencies and sums amounts
		Money sum = SEK100.add(EUR10);
		assertEquals(SEK100.getCurrency(), sum.getCurrency());
		assertEquals(20000, sum.getAmount(), 0.01);
	}

	@Test
	public void testSub() {
		// Ensure substracting Money correctly converts currencies and sums amounts
		Money diff = SEK200.sub(EUR10);
		assertEquals(SEK200.getCurrency(), diff.getCurrency());
		assertEquals(10000, diff.getAmount(), 0.01);
	}

	@Test
	public void testIsZero() {
		// Ensure correct identification if zero-value Money
		assertTrue(SEK0.isZero());
		assertFalse(SEK100.isZero());
	}

	@Test
	public void testNegate() {
		// Ensure correct negation
		Money neg = SEK100.negate();
		assertEquals(-10000, neg.getAmount(), 0.0001);
	}

	@Test
	public void testCompareTo() {
		// Ensure Money is ordered base on global/universal value
		assertTrue(SEK100.compareTo(SEK200) < 0);
		assertTrue(SEK200.compareTo(SEK100) > 0);
		assertTrue(SEK100.compareTo(SEK100) == 0);
	}
}
