import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class WidthCalculatorTest {

    @Test
    void testBasicCase() {
        List<Integer> result = WidthCalculator.calculateWidths(100, Arrays.asList(50, -3, -2));
        List<Integer> expected = Arrays.asList(50, 30, 20);
        assertEquals(expected, result);
    }

    @Test
    void testOnlyFixedWidths() {
        List<Integer> result = WidthCalculator.calculateWidths(100, Arrays.asList(30, 40, 20));
        List<Integer> expected = Arrays.asList(30, 40, 20);
        assertEquals(expected, result);
    }

    @Test
    void testOnlyProportionalWidths() {
        List<Integer> result = WidthCalculator.calculateWidths(100, Arrays.asList(-1, -1, -2));
        List<Integer> expected = Arrays.asList(25, 25, 50);
        assertEquals(expected, result);
    }

    @Test
    void testMixedWithZero() {
        List<Integer> result = WidthCalculator.calculateWidths(100, Arrays.asList(40, 0, -3, -1));
        List<Integer> expected = Arrays.asList(40, 0, 45, 15);
        assertEquals(expected, result);
    }

    @Test
    void testExactFit() {
        List<Integer> result = WidthCalculator.calculateWidths(100, Arrays.asList(25, 25, 25, 25));
        List<Integer> expected = Arrays.asList(25, 25, 25, 25);
        assertEquals(expected, result);
    }

    @Test
    void testEmptySpecs() {
        List<Integer> result = WidthCalculator.calculateWidths(100, Arrays.asList());
        assertTrue(result.isEmpty());
    }

    @Test
    void testSingleElement() {
        List<Integer> result = WidthCalculator.calculateWidths(100, Arrays.asList(-1));
        List<Integer> expected = Arrays.asList(100);
        assertEquals(expected, result);
    }
}