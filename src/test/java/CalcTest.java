import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalcTest {

    Calc calc = new Calc();

    @Test
    void testAddition() {
        assertEquals(10, calc.add(5, 5));
    }

    @Test
    void testSubtraction() {
        assertEquals(5, calc.subtract(10, 5));
    }

    @Test
    void testMultiplication() {
        assertEquals(20, calc.multiply(4, 5));
    }

    @Test
    void testDivision() {
        assertEquals(5, calc.divide(10, 2));
    }
}