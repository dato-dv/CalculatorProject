import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {

    Calculator calculator = new Calculator();

    // ტესტი 1 - შეკრების შემოწმება
    @Test
    public void testAddition() {
        assertEquals(5, calculator.add(2, 3));
    }

    // ტესტი 2 - გამოკლების შემოწმება
    @Test
    public void testSubtraction() {
        assertEquals(6, calculator.subtract(10, 4));
    }

    // ტესტი 3 - პარამეტრიზებული ტესტი
    @ParameterizedTest
    @CsvSource({
            "2, 3, 6",
            "4, 5, 20",
            "3, 3, 9",
            "10, 2, 20"
    })
    public void testMultiplication(int a, int b, int expected) {
        assertEquals(expected, calculator.multiply(a, b));
    }
}
