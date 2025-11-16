import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BackspaceCompareTest {

    @Test
    void testBothBecomeAc() {
        assertTrue(BackspaceCompare.compareStrings("ab#c", "ad#c"));
    }

    @Test
    void testBothBecomeEmpty() {
        assertTrue(BackspaceCompare.compareStrings("ab##", "c#d#"));
    }

    @Test
    void testDifferentResults() {
        assertFalse(BackspaceCompare.compareStrings("a#c", "b"));
    }

    @Test
    void testMultipleBackspaces() {
        assertTrue(BackspaceCompare.compareStrings("######abc", "#abc"));
    }

    @Test
    void testEmptyStrings() {
        assertTrue(BackspaceCompare.compareStrings("", ""));
    }

    @Test
    void testOnlyBackspaces() {
        assertTrue(BackspaceCompare.compareStrings("######", "###"));
    }

    @Test
    void testComplexCase() {
        assertTrue(BackspaceCompare.compareStrings("a##b", "b"));
    }

    @Test
    void testBackspaceAtBeginning() {
        assertTrue(BackspaceCompare.compareStrings("#abc", "abc"));
    }


}