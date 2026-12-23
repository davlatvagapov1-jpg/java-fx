package restaurant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;

class OrderTest {

    private static final Dish SOUP = new Dish("Суп", new BigDecimal("320"));
    private static final Dish TEA = new Dish("Чай", new BigDecimal("99.50"));

    @Test
    void computesLineCostsAndTotal() {
        Order order = new Order();
        order.add(SOUP, 2);
        order.add(TEA, 3);
        List<OrderLine> lines = order.lines();
        assertEquals(2, lines.size());
        assertEquals(0, new BigDecimal("640").compareTo(lines.get(0).cost()));
        assertEquals(0, new BigDecimal("298.5").compareTo(lines.get(1).cost()));
        assertEquals(0, new BigDecimal("938.5").compareTo(order.total()));
    }

    @Test
    void sameDishIsMerged() {
        Order order = new Order();
        order.add(SOUP, 1);
        order.add(SOUP, 2);
        assertEquals(List.of(new OrderLine(SOUP, 3)), order.lines());
    }

    @Test
    void emptyOrderAndWrongQuantity() {
        Order order = new Order();
        assertTrue(order.isEmpty());
        assertEquals(0, BigDecimal.ZERO.compareTo(order.total()));
        assertThrows(IllegalArgumentException.class, () -> order.add(SOUP, 0));
    }

    @Test
    void formatsMoney() {
        assertEquals("1 280 ₽", Money.format(new BigDecimal("1280")));
        assertEquals("99,5 ₽", Money.format(new BigDecimal("99.50")));
    }
}
