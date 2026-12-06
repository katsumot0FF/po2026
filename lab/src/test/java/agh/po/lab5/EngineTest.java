package agh.po.lab5;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EngineTest {
    private final Engine engine = new Engine("Test", 120, 4000, "1.6", 6000);

    @Test
    void startAndStop() {
        assertEquals(0, engine.getRPM());
        engine.start();
        assertEquals(1000, engine.getRPM());
        engine.stop();
        assertEquals(0, engine.getRPM());
    }

    @Test
    void changeRPMUsesArgument() {
        engine.start();
        engine.increaseRPM(700);
        assertEquals(1700, engine.getRPM());
        engine.decreaseRPM(300);
        assertEquals(1400, engine.getRPM());
        assertEquals(6000, engine.getMaxRPM());
    }

    @Test
    void rpmCannotExceedLimits() {
        engine.start();
        engine.increaseRPM(Integer.MAX_VALUE);
        assertEquals(6000, engine.getRPM());
        engine.decreaseRPM(Integer.MAX_VALUE);
        assertEquals(0, engine.getRPM());
        assertThrows(IllegalArgumentException.class, () -> engine.increaseRPM(-1));
        assertThrows(IllegalArgumentException.class, () -> engine.decreaseRPM(-1));
        assertEquals(0, engine.getRPM());
    }

    @Test
    void smallMaximumAndInvalidMaximum() {
        Engine small = new Engine("Test", 10, 100, "Small", 500);
        small.start();
        assertEquals(500, small.getRPM());
        assertThrows(IllegalArgumentException.class,
                () -> new Engine("Test", 10, 100, "Invalid", 0));
    }
}
