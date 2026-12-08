package hello;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {
    @Test
    void addsOneAndOne() {
        assertEquals(2.0, Calculator.evaluate("1+1"), 0.000001);
    }

    @Test
    void appliesOperatorPrecedence() {
        assertEquals(6.0, Calculator.evaluate("2+2*2"), 0.000001);
    }

    @Test
    void evaluatesDivisionAndSubtraction() {
        assertEquals(2.0, Calculator.evaluate("14/2 -5"), 0.000001);
    }

    @Test
    void evaluatesParenthesesAndDecimals() {
        assertEquals(-5.0, Calculator.evaluate("(1.5+1)*-2"), 0.000001);
    }

    @Test
    void rejectsInvalidExpression() {
        assertThrows(IllegalArgumentException.class, () -> Calculator.evaluate("2+*3"));
        assertThrows(IllegalArgumentException.class, () -> Calculator.evaluate("2(3)"));
        assertThrows(IllegalArgumentException.class, () -> Calculator.evaluate("4/0"));
    }

    /* Deliberately incorrect expectation for the first build.
    @Test
    void deliberatelyFails() {
        assertEquals(2.0, Calculator.evaluate("5-1"), 0.000001);
    }
    */
}