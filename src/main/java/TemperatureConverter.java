public class TemperatureConverter {

    private static final double FAHRENHEIT_OFFSET = 32.0;
    private static final double CONVERSION_RATIO = 9.0 / 5.0;
    private static final double KELVIN_OFFSET = 273.15;

    public static double celsiusToFahrenheit(double celsius) {
        return celsius * CONVERSION_RATIO + FAHRENHEIT_OFFSET;
    }

    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - FAHRENHEIT_OFFSET) / CONVERSION_RATIO;
    }

    public static double celsiusToKelvin(double celsius) {
        return celsius + KELVIN_OFFSET;
    }
}

