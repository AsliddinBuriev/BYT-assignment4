package task4_part1;

import org.junit.jupiter.api.Test;
import task4_part1.Shape;
import task4_part1.Sphere;

import static org.junit.jupiter.api.Assertions.*;

public class SphereTest {
    private final double DELTA = 0.001;

    @Test
    void testSphereCalculateArea() {
        Shape sphere = new Sphere(5);
        assertEquals(314.159, sphere.calculateArea(), DELTA);
    }

    @Test
    void testSphereCalculateVolume() {
        Shape sphere = new Sphere(5);
        assertEquals(523.598, sphere.calculateVolume(), DELTA);
    }
}