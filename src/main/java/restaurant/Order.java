package restaurant;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Order {

    private final Map<Dish, Integer> items = new LinkedHashMap<>();

    public void add(Dish dish, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество порций должно быть положительным");
        }
        items.merge(dish, quantity, Integer::sum);
    }

    public List<OrderLine> lines() {
        List<OrderLine> lines = new ArrayList<>();
        items.forEach((dish, quantity) -> lines.add(new OrderLine(dish, quantity)));
        return lines;
    }

    public BigDecimal total() {
        return lines().stream()
                .map(OrderLine::cost)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
