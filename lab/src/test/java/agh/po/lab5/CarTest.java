package agh.po.lab5;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CarTest {
    @Test
    void turnOnAndOff() {
        Car car = new Car();
        assertNotNull(car.getEngine());
        assertNotNull(car.getPosition());
        assertSame(car.getClutch(), car.getTransmission().getClutch());
        car.turnOn();
        assertTrue(car.isTurnedOn());
        assertEquals(1000, car.getEngine().getRPM());
        car.getClutch().press();
        car.getTransmission().increaseGear();
        car.getClutch().release();
        car.turnOff();
        assertFalse(car.isTurnedOn());
        assertEquals(0, car.getEngine().getRPM());
        assertEquals(0, car.getTransmission().getCurrentGear());
    }
}
