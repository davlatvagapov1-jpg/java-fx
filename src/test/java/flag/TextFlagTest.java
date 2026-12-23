package flag;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class TextFlagTest {

    @Test
    void joinsColorNames() {
        assertEquals("Красный, Зелёный, Белый",
                TextFlag.message(FlagColor.RED, FlagColor.GREEN, FlagColor.WHITE));
    }

    @Test
    void requiresThreeColors() {
        assertThrows(IllegalArgumentException.class, () -> TextFlag.message(FlagColor.RED, FlagColor.BLUE));
        assertThrows(IllegalArgumentException.class, () -> TextFlag.message(FlagColor.RED, null, FlagColor.BLUE));
    }
}
