package Task4;

import static org.junit.Assert.assertEquals;
import java.util.Arrays;
import java.util.Collection;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
@RunWith(Parameterized.class)
public class TemperatureConverterTest {
	
	private double celsius;
	private double expectedFahrenheit;
	public TemperatureConverterTest(double celsius, double expectedFahrenheit) {
		this.celsius = celsius;
		this.expectedFahrenheit = expectedFahrenheit;
	}
	@Parameterized.Parameters
	public static Collection parameters(){
		return Arrays.asList(new Object[][] {
			{0.0,32.0},
			{100.0,212.0},
			{-10.0,14.0},
			{25.0,77.0}
		});
	}
	
	
	@Test
	public void test() {
		double result = TemperatureConverter.celsiusToFahrenheit(celsius);
		assertEquals(expectedFahrenheit, result, 0.001);
	}

}
