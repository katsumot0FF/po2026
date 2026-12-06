package agh.po.lab5;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClutchTest {
    @Test
    void pressAndRelease() {
        Clutch clutch = new Clutch("Test", 8, 600, "Standard");
        assertFalse(clutch.isPressed());
        clutch.press();
        assertTrue(clutch.isPressed());
        clutch.release();
        assertFalse(clutch.isPressed());
    }
}
