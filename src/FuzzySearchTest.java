import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class FuzzySearchTest {

    @Test
    void testSearchJoh() {
        List<String> contacts = Arrays.asList(
                "John Smith", "Mike Marley", "Hillary Cosplay", "Mark Johnson"
        );
        List<String> result = FuzzySearch.fuzzySearch("Joh", contacts);
        List<String> expected = Arrays.asList("John Smith", "Mark Johnson");
        assertEquals(expected, result);
    }

    @Test
    void testSearchMJohn() {
        List<String> contacts = Arrays.asList(
                "John Smith", "Mike Marley", "Hillary Cosplay", "Mark Johnson"
        );
        List<String> result = FuzzySearch.fuzzySearch("m John", contacts);
        List<String> expected = Arrays.asList("Mark Johnson");
        assertEquals(expected, result);
    }

    @Test
    void testSearchKeng() {
        List<String> contacts = Arrays.asList(
                "John Smith", "Mike Marley", "Hillary Cosplay", "Mark Johnson",
                "Kamil Englo", "Mjohn Kengsman", "Mjohn Keng"
        );
        List<String> result = FuzzySearch.fuzzySearch("keng", contacts);
        List<String> expected = Arrays.asList("Kamil Englo", "Mjohn Kengsman", "Mjohn Keng");
        assertEquals(expected, result);
    }

    @Test
    void testEmptyInput() {
        List<String> contacts = Arrays.asList("John Smith", "Mike Marley");
        List<String> result = FuzzySearch.fuzzySearch("", contacts);
        assertTrue(result.isEmpty());
    }

    @Test
    void testNullInput() {
        List<String> contacts = Arrays.asList("John Smith", "Mike Marley");
        List<String> result = FuzzySearch.fuzzySearch(null, contacts);
        assertTrue(result.isEmpty());
    }

    @Test
    void testEmptyDataSet() {
        List<String> result = FuzzySearch.fuzzySearch("test", Arrays.asList());
        assertTrue(result.isEmpty());
    }

    @Test
    void testCaseInsensitive() {
        List<String> contacts = Arrays.asList("JOHN SMITH", "john smith", "John Smith");
        List<String> result = FuzzySearch.fuzzySearch("joh", contacts);
        List<String> expected = Arrays.asList("JOHN SMITH", "john smith", "John Smith");
        assertEquals(expected, result);
    }
}