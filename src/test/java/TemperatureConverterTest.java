import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TemperatureConverterTest {

    private static final double TOLERANCE = 0.001;

    // Required Test 1
    @Test
    void testCelsiusToFahrenheitFreezing() {
        assertEquals(32.0,
                TemperatureConverter.celsiusToFahrenheit(0),
                TOLERANCE);
    }

    // Required Test 2
    @Test
    void testCelsiusToFahrenheitBoiling() {
        assertEquals(200.0,
                TemperatureConverter.celsiusToFahrenheit(100),
                TOLERANCE);
    }

    // Required Test 3
    @Test
    void testFahrenheitToCelsiusFreezing() {
        assertEquals(0.0,
                TemperatureConverter.fahrenheitToCelsius(32),
                TOLERANCE);
    }

    // Required Test 4
    @Test
    void testFahrenheitToCelsiusBoiling() {
        assertEquals(100.0,
                TemperatureConverter.fahrenheitToCelsius(212),
                TOLERANCE);
    }

    // Required Test 5
    @Test
    void testCelsiusToKelvinNormal() {
        assertEquals(298.15,
                TemperatureConverter.celsiusToKelvin(25),
                TOLERANCE);
    }

    // Required Test 6
    @Test
    void testCelsiusToKelvinNegative() {
        assertEquals(263.15,
                TemperatureConverter.celsiusToKelvin(-10),
                TOLERANCE);
    }

    // Bonus Test 1
    @Test
    void testAbsoluteZero() {
        assertEquals(0.0,
                TemperatureConverter.celsiusToKelvin(-273.15),
                TOLERANCE);
    }

    // Bonus Test 2
    @Test
    void testNegativeFortyCelsius() {
        assertEquals(-40.0,
                TemperatureConverter.celsiusToFahrenheit(-40),
                TOLERANCE);
    }

    // Bonus Test 3
    @Test
    void testNegativeFortyFahrenheit() {
        assertEquals(-40.0,
                TemperatureConverter.fahrenheitToCelsius(-40),
                TOLERANCE);
    }
}
