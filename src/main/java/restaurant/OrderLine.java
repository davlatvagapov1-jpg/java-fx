package restaurant;

import java.math.BigDecimal;

public record OrderLine(Dish dish, int quantity) {

    public BigDecimal cost() {
        return dish.price().multiply(BigDecimal.valueOf(quantity));
    }
}
