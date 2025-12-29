package Task4;

public class TemperatureConverter {
	private double celsius;
	
	public TemperatureConverter(double celcius) {
		this.celsius = celsius;
	}


	public void setCelsius(double celsius) {
		this.celsius = celsius;
	}


	public double getCelsius() {
		return celsius;
	}

	public static double celsiusToFahrenheit(double celsius) {
		return (celsius * 9/5) + 32;
	}
}
