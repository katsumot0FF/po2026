
package agh.po.lab3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;

class CodingbatTest {

    private final Codingbat codingbat = new Codingbat();

    @Test
    void sleepInTest() {
        assertTrue(codingbat.sleepIn(false, false));
        assertFalse(codingbat.sleepIn(true, false));
        assertTrue(codingbat.sleepIn(false, true));
        assertTrue(codingbat.sleepIn(true, true));
    }

    @Test
    void stringTimesTest() {
        assertEquals("HiHi", codingbat.stringTimes("Hi", 2));
        assertEquals("HiHiHi", codingbat.stringTimes("Hi", 3));
        assertEquals("Hi", codingbat.stringTimes("Hi", 1));
        assertEquals("", codingbat.stringTimes("Hi", 0));
        assertEquals("", codingbat.stringTimes("", 3));
    }

    @Test
    void withoutX2Test() {
        assertEquals("Hi", codingbat.withoutX2("xHi"));
        assertEquals("Hi", codingbat.withoutX2("Hxi"));
        assertEquals("Hi", codingbat.withoutX2("xxHi"));
        assertEquals("Hi", codingbat.withoutX2("Hi"));
        assertEquals("Hex", codingbat.withoutX2("Hex"));
        assertEquals("", codingbat.withoutX2("x"));
        assertEquals("", codingbat.withoutX2(""));
    }

    @Test
    void fizzBuzzTest() {
        String[] expected = {
                "1", "2", "Fizz", "4", "Buzz"
        };

        assertArrayEquals(expected, codingbat.fizzBuzz(1, 6));

        assertArrayEquals(
                new String[]{"FizzBuzz"},
                codingbat.fizzBuzz(15, 16)
        );

        assertArrayEquals(
                new String[]{},
                codingbat.fizzBuzz(5, 5)
        );
    }

    @Test
    void mapAB3Test() {
        Map<String, String> map1 = new HashMap<>();
        map1.put("a", "aaa");
        map1.put("c", "cake");

        assertEquals(
                Map.of("a", "aaa", "b", "aaa", "c", "cake"),
                Codingbat.mapAB3(map1)
        );

        Map<String, String> map2 = new HashMap<>();
        map2.put("b", "bbb");

        assertEquals(
                Map.of("a", "bbb", "b", "bbb"),
                Codingbat.mapAB3(map2)
        );

        Map<String, String> map3 = new HashMap<>();
        map3.put("a", "aaa");
        map3.put("b", "bbb");

        assertEquals(
                Map.of("a", "aaa", "b", "bbb"),
                Codingbat.mapAB3(map3)
        );

        Map<String, String> map4 = new HashMap<>();
        map4.put("c", "cake");

        assertEquals(
                Map.of("c", "cake"),
                Codingbat.mapAB3(map4)
        );
    }

    @Test
    void wordMultipleTest() {
        assertEquals(
                Map.of("a", true, "b", true, "c", false),
                codingbat.wordMultiple(
                        new String[]{"a", "b", "a", "c", "b"}
                )
        );

        assertEquals(
                Map.of("a", false, "b", false, "c", false),
                codingbat.wordMultiple(
                        new String[]{"c", "b", "a"}
                )
        );

        assertEquals(
                Map.of("c", true),
                codingbat.wordMultiple(
                        new String[]{"c", "c", "c", "c"}
                )
        );

        assertEquals(
                Map.of(),
                codingbat.wordMultiple(new String[]{})
        );
    }
}
