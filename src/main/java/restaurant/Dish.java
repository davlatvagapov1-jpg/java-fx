package restaurant;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public record Dish(String name, BigDecimal price) {

    public Dish {
        Objects.requireNonNull(name);
        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException("Цена блюда должна быть неотрицательной");
        }
    }

    public static List<Dish> menu() {
        return List.of(
                new Dish("Борщ со сметаной", new BigDecimal("320")),
                new Dish("Салат «Цезарь» с курицей", new BigDecimal("410")),
                new Dish("Паста карбонара", new BigDecimal("450")),
                new Dish("Стейк из говядины", new BigDecimal("890")),
                new Dish("Чизкейк", new BigDecimal("290")),
                new Dish("Морс клюквенный", new BigDecimal("150")));
    }
}
