package org.example;

import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    @Test
    public void testHappyAverage() {
        int[] intArray = {1, 2, 3, 4, 5};
        double average = Main.average(intArray);
        assertEquals(3, average);
    }

    @Test
    public void testEmptyArray() {
        int[] intArray = {};
        double average = Main.average(intArray);
        assertEquals(0, average);
    }

    @Test
    public void testZerosArray() {
        int[] intArray = {0, 0, 0, 0, 0};
        double average = Main.average(intArray);
        assertEquals(0, average);
    }
}
