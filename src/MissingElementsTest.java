import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MissingElementsTest {

    @Test
    void testBasicCase() {
        List<Integer> result = MissingElements.findMissingElements(
                Arrays.asList(1, 2, 3), Arrays.asList(3, 4));
        List<Integer> expected = Arrays.asList(1, 2);
        assertEquals(expected, result);
    }

    @Test
    void testAllElementsPresent() {
        List<Integer> result = MissingElements.findMissingElements(
                Arrays.asList(1, 2, 3), Arrays.asList(1, 2, 3));
        assertTrue(result.isEmpty());
    }

    @Test
    void testNoCommonElements() {
        List<Integer> result = MissingElements.findMissingElements(
                Arrays.asList(1, 2, 3), Arrays.asList(4, 5, 6));
        List<Integer> expected = Arrays.asList(1, 2, 3);
        assertEquals(expected, result);
    }

    @Test
    void testEmptyList2() {
        List<Integer> result = MissingElements.findMissingElements(
                Arrays.asList(1, 2, 3), Arrays.asList());
        List<Integer> expected = Arrays.asList(1, 2, 3);
        assertEquals(expected, result);
    }

    @Test
    void testEmptyList1() {
        List<Integer> result = MissingElements.findMissingElements(
                Arrays.asList(), Arrays.asList(1, 2, 3));
        assertTrue(result.isEmpty());
    }

    @Test
    void testDuplicatesInList1() {
        List<Integer> result = MissingElements.findMissingElements(
                Arrays.asList(1, 1, 2, 3), Arrays.asList(1, 3));
        List<Integer> expected = Arrays.asList(1, 2);
        assertEquals(expected, result);
    }

    @Test
    void testLargeNumbers() {
        List<Integer> result = MissingElements.findMissingElements(
                Arrays.asList(10, 20, 30, 40), Arrays.asList(15, 20, 35));
        List<Integer> expected = Arrays.asList(10, 30, 40);
        assertEquals(expected, result);
    }

    @Test
    void testSingleElementLists() {
        List<Integer> result = MissingElements.findMissingElements(
                Arrays.asList(5), Arrays.asList(5));
        assertTrue(result.isEmpty());
    }
}