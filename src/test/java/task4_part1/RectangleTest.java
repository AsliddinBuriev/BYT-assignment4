package task4_part1;

import org.junit.jupiter.api.Test;
import task4_part1.Rectangle;
import task4_part1.Shape;

import static org.junit.jupiter.api.Assertions.*;

class RectangleTest {
    private final double DELTA = 0.001;
    @Test
    void calculateArea() {
        //Area: 32.000
        Shape rectangle = new Rectangle(4, 8);
        double area = rectangle.calculateArea();
        assertEquals(32.000, area,  DELTA);
    }

    @Test
    void calculateVolume() {
        //Volume: 0.000
        Shape rectangle = new Rectangle(4, 8);
        double volume = rectangle.calculateVolume();
        assertEquals(0.000, volume,  DELTA);
    }
}