package b_Money;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class CurrencyTest {
	Currency SEK, DKK, NOK, EUR;
	
	@Before
	public void setUp() throws Exception {
		SEK = new Currency("SEK", 0.15);
		DKK = new Currency("DKK", 0.20);
		EUR = new Currency("EUR", 1.5);
	}

	@Test
	public void testGetName() {
		// Ensure Currency returns the correct name
		assertEquals("SEK", SEK.getName());
		assertEquals("DKK", DKK.getName());
		assertEquals("EUR", EUR.getName());
	}
	
	@Test
	public void testGetRate() {
		// Ensure Currency returns the correct exchange rate
		assertEquals(0.15, SEK.getRate(), 0.0001);
		assertEquals(0.20, DKK.getRate(), 0.0001);
		assertEquals(1.5, EUR.getRate(), 0.0001);
	}
	
	@Test
	public void testSetRate() {
		// Ensure correct exchange rate updating
		SEK.setRate(0.22);
		assertEquals(0.22, SEK.getRate(), 0.0001);
	}
	
	@Test
	public void testGlobalValue() {
		// Ensure correct global value converting
		assertEquals(0.15*100, SEK.universalValue(100), 0.0001);
		assertEquals(0.20*50, DKK.universalValue(50), 0.0001);
		assertEquals(1.5*2, EUR.universalValue(2), 0.0001);
	}
	
	@Test
	public void testValueInThisCurrency() {
		// Ensure correct converting between currencies
		double DKKamount = DKK.valueInThisCurrency(100, SEK);
		assertEquals(75, DKKamount, 0.0001);
		double SEKamount = SEK.valueInThisCurrency(200, EUR);
		assertEquals(2000, SEKamount, 0.0001);
	}

}
