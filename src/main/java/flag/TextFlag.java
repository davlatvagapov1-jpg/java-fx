package flag;

import java.util.Arrays;
import java.util.stream.Collectors;

public final class TextFlag {

    public static final int STRIPES = 3;

    private TextFlag() {
    }

    public static String message(FlagColor... stripes) {
        if (stripes.length != STRIPES || Arrays.stream(stripes).anyMatch(c -> c == null)) {
            throw new IllegalArgumentException("Нужно выбрать цвет для каждой из трёх полос");
        }
        return Arrays.stream(stripes)
                .map(FlagColor::title)
                .collect(Collectors.joining(", "));
    }
}
