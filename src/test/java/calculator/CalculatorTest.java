package calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    private void type(String keys) {
        for (char c : keys.toCharArray()) {
            switch (c) {
                case '+' -> calc.operation(Operation.ADD);
                case '-' -> calc.operation(Operation.SUBTRACT);
                case '*' -> calc.operation(Operation.MULTIPLY);
                case '/' -> calc.operation(Operation.DIVIDE);
                case '=' -> calc.equalsPressed();
                case '.' -> calc.point();
                case 'n' -> calc.toggleSign();
                case 'c' -> calc.clear();
                default -> calc.digit(c - '0');
            }
        }
    }

    @Test
    void addsRealNumbersWithoutBinaryError() {
        type("0.1+0.2=");
        assertEquals("0.3", calc.display());
    }

    @Test
    void operationsAreAppliedSequentially() {
        type("2+3*4=");
        assertEquals("20", calc.display());
    }

    @Test
    void intermediateResultIsShown() {
        type("12+8-");
        assertEquals("20", calc.display());
        assertEquals("20 −", calc.expression());
    }

    @Test
    void negativeNumbers() {
        type("5n*3=");
        assertEquals("-15", calc.display());
        type("c7-n2=");
        assertEquals("9", calc.display());
    }

    @Test
    void divisionGivesDecimal() {
        type("1/4=");
        assertEquals("0.25", calc.display());
        type("c10/3=");
        assertEquals("3.33333333333333", calc.display());
    }

    @Test
    void divisionByZeroIsReported() {
        type("7/0=");
        assertTrue(calc.hasError());
        assertEquals(Calculator.DIVISION_BY_ZERO, calc.display());
        type("4");
        assertFalse(calc.hasError());
        assertEquals("4", calc.display());
    }

    @Test
    void divisionByZeroInChain() {
        type("8/0+");
        assertTrue(calc.hasError());
    }

    @Test
    void lastOperatorWins() {
        type("6+*2=");
        assertEquals("12", calc.display());
    }

    @Test
    void resultCanBeUsedFurther() {
        type("2*5=+1=");
        assertEquals("11", calc.display());
    }

    @Test
    void digitAfterResultStartsNewNumber() {
        type("2*5=3");
        assertEquals("3", calc.display());
    }

    @Test
    void singlePointAndLeadingZero() {
        type("00.5.5");
        assertEquals("0.55", calc.display());
    }
}
