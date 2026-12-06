package agh.po.lab5;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TransmissionTest {
    private final Clutch clutch = new Clutch("Test", 8, 600, "Standard");
    private final Transmission transmission =
            new Transmission("Test", 45, 2500, "3-speed", 3, clutch);

    @Test
    void gearChangesAndLimits() {
        clutch.press();
        assertEquals(0, transmission.getCurrentGear());
        transmission.decreaseGear();
        assertEquals(0, transmission.getCurrentGear());
        transmission.increaseGear();
        assertEquals(1, transmission.getCurrentGear());
        transmission.increaseGear();
        transmission.increaseGear();
        transmission.increaseGear();
        assertEquals(3, transmission.getCurrentGear());
        transmission.decreaseGear();
        assertEquals(2, transmission.getCurrentGear());
        assertEquals(3, transmission.getNumberOfGears());
    }

    @Test
    void cannotShiftWithoutClutch() {
        assertThrows(IllegalStateException.class, transmission::increaseGear);
        assertEquals(0, transmission.getCurrentGear());
        clutch.press();
        transmission.increaseGear();
        clutch.release();
        assertThrows(IllegalStateException.class, transmission::decreaseGear);
        assertEquals(1, transmission.getCurrentGear());
    }

    @Test
    void defaultConstructorAndReset() {
        Transmission standard = new Transmission("Test", 45, 2500, "Standard");
        assertNotNull(standard.getClutch());
        assertEquals(5, standard.getNumberOfGears());
        standard.getClutch().press();
        standard.increaseGear();
        assertEquals(0.2, standard.getCurrentGearRatio(), 1e-9);
        standard.getClutch().release();
        standard.resetGear();
        assertEquals(0, standard.getCurrentGear());
    }
}
