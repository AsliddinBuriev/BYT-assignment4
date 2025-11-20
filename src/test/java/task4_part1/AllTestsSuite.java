package task4_part1;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

/**
 * This is for running all the tests together
 */

@Suite
@SelectClasses({ SphereTest.class, RectangleTest.class, CylinderTest.class, CubeTest.class})
public class AllTestsSuite { }
