package calculator;

import java.math.BigDecimal;
import java.math.MathContext;

public class Calculator {

    public static final String DIVISION_BY_ZERO = "Ошибка: деление на ноль";

    private static final int MAX_DIGITS = 15;
    private static final MathContext PRECISION = new MathContext(MAX_DIGITS);

    private BigDecimal accumulator;
    private Operation pending;
    private String entry = "0";
    private boolean fresh = true;
    private boolean operandReady = true;
    private String error;

    public void digit(int d) {
        if (d < 0 || d > 9) {
            throw new IllegalArgumentException("Ожидается цифра от 0 до 9");
        }
        startEntryIfNeeded();
        if (digitCount() >= MAX_DIGITS) {
            return;
        }
        if (entry.equals("0")) {
            entry = String.valueOf(d);
        } else if (entry.equals("-0")) {
            entry = "-" + d;
        } else {
            entry += d;
        }
    }

    public void point() {
        startEntryIfNeeded();
        if (!entry.contains(".")) {
            entry += ".";
        }
    }

    public void toggleSign() {
        if (error != null) {
            return;
        }
        if (fresh && !operandReady) {
            entry = "0";
            fresh = false;
        }
        entry = entry.startsWith("-") ? entry.substring(1) : "-" + entry;
        operandReady = true;
    }

    public void operation(Operation operation) {
        if (error != null) {
            return;
        }
        if (pending == null) {
            accumulator = value();
        } else if (operandReady) {
            calculate();
            if (error != null) {
                return;
            }
        }
        pending = operation;
        fresh = true;
        operandReady = false;
    }

    public void equalsPressed() {
        if (error != null || pending == null || !operandReady) {
            return;
        }
        calculate();
        pending = null;
        fresh = true;
    }

    public void clear() {
        accumulator = null;
        pending = null;
        entry = "0";
        fresh = true;
        operandReady = true;
        error = null;
    }

    public String display() {
        return error != null ? error : entry;
    }

    public String expression() {
        if (error != null || pending == null) {
            return "";
        }
        return format(accumulator) + " " + pending.symbol();
    }

    public boolean hasError() {
        return error != null;
    }

    private void calculate() {
        try {
            accumulator = pending.apply(accumulator, value());
            entry = format(accumulator);
        } catch (ArithmeticException e) {
            error = DIVISION_BY_ZERO;
            accumulator = null;
            pending = null;
        }
    }

    private void startEntryIfNeeded() {
        if (error != null) {
            clear();
        }
        if (fresh) {
            entry = "0";
            fresh = false;
        }
        operandReady = true;
    }

    private BigDecimal value() {
        return new BigDecimal(entry.endsWith(".") ? entry + "0" : entry);
    }

    private int digitCount() {
        return entry.replace("-", "").replace(".", "").length();
    }

    static String format(BigDecimal number) {
        BigDecimal rounded = number.round(PRECISION).stripTrailingZeros();
        if (rounded.signum() == 0) {
            return "0";
        }
        String plain = rounded.toPlainString();
        return plain.length() > MAX_DIGITS + 2 ? rounded.toString() : plain;
    }
}
