package task4_part1;

import org.junit.jupiter.api.Test;
import task4_part1.Cube;
import task4_part1.Shape;

import static org.junit.jupiter.api.Assertions.*;

class CubeTest {
    private final double DELTA = 0.001;

    @Test
    void calculateArea() {
        // Area: 96.000
        Shape cube = new Cube(4);
        double area = cube.calculateArea();
        assertEquals(96.000,  area, DELTA);
    }

    @Test
    void calculateVolume() {
        //Volume: 64.000
        Shape cube = new Cube(4);
        double volume = cube.calculateVolume();
        assertEquals(64.000,  volume, DELTA);
    }
}