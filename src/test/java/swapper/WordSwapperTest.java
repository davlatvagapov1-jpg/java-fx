package swapper;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WordSwapperTest {

    @Test
    void movesTextBackAndForth() {
        WordSwapper swapper = new WordSwapper();
        swapper.setLeft("привет");
        assertEquals(WordSwapper.FORWARD, swapper.arrow());

        swapper.swap();
        assertEquals("", swapper.getLeft());
        assertEquals("привет", swapper.getRight());
        assertEquals(WordSwapper.BACKWARD, swapper.arrow());

        swapper.swap();
        assertEquals("привет", swapper.getLeft());
        assertEquals("", swapper.getRight());
        assertEquals(WordSwapper.FORWARD, swapper.arrow());
    }

    @Test
    void textTypedIntoSecondFieldReturns() {
        WordSwapper swapper = new WordSwapper();
        swapper.swap();
        swapper.setRight("мир");
        swapper.swap();
        assertEquals("мир", swapper.getLeft());
    }
}
