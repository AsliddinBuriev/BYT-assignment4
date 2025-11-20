package task4_part1;

import org.junit.jupiter.api.Test;
import task4_part1.Cylinder;
import task4_part1.Shape;

import static org.junit.jupiter.api.Assertions.*;

class CylinderTest {
    private final double DELTA = 0.001;

    @Test
    void calculateArea() {
        Shape cylinder = new Cylinder(3, 7);
        double area = cylinder.calculateArea();
        assertEquals(188.496, area, DELTA);
    }

    @Test
    void calculateVolume() {
        Shape cylinder = new Cylinder(3, 7);
        double volume = cylinder.calculateVolume();
        assertEquals(197.920, volume, DELTA);
    }
}