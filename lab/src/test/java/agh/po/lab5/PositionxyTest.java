package agh.po.lab5;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PositionxyTest {
    private static final double EPS = 1e-9;

    @Test
    void moveOneStep() {
        Positionxy position = new Positionxy(0, 0);
        Positionxy target = new Positionxy(3, 4);
        position.move(0.1, 10, target);
        assertEquals(0.6, position.getX(), EPS);
        assertEquals(0.8, position.getY(), EPS);
        assertEquals(1.0, Math.hypot(position.getX(), position.getY()), EPS);
        assertEquals(3.0, target.getX(), EPS);
        assertEquals(4.0, target.getY(), EPS);
    }

    @Test
    void doesNotOvershootAndStopsAtTarget() {
        Positionxy position = new Positionxy(0, 0);
        Positionxy target = new Positionxy(3, 4);
        position.move(1, 10, target);
        assertEquals(3.0, position.getX(), EPS);
        assertEquals(4.0, position.getY(), EPS);
        position.move(0.1, 10, target);
        assertEquals(3.0, position.getX(), EPS);
        assertEquals(4.0, position.getY(), EPS);
    }

    @Test
    void zeroTimeAndZeroVelocity() {
        Positionxy position = new Positionxy(1, 2);
        Positionxy target = new Positionxy(3, 4);
        position.move(0, 10, target);
        assertEquals(1.0, position.getX(), EPS);
        assertEquals(2.0, position.getY(), EPS);
        position.move(0.1, 0, target);
        assertEquals(1.0, position.getX(), EPS);
        assertEquals(2.0, position.getY(), EPS);
    }

    @Test
    void invalidArguments() {
        Positionxy position = new Positionxy();
        Positionxy target = new Positionxy(3, 4);
        assertThrows(IllegalArgumentException.class, () -> position.move(0.1, 10, null));
        assertThrows(IllegalArgumentException.class, () -> position.move(-0.1, 10, target));
        assertThrows(IllegalArgumentException.class, () -> position.move(0.1, -10, target));
    }
}
