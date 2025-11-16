import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MonotonicSubarrayTest {

    @Test
    void testStrictlyDecreasing() {
        int[] arr = {2, 7, 5, 4, 4, 3};
        int[] result = MonotonicSubarray.findLongestMonotonicSubarrayV3(arr);
        assertArrayEquals(new int[]{1, 3}, result);
    }

    @Test
    void testSingleElement() {
        int[] arr = {1, 1};
        int[] result = MonotonicSubarray.findLongestMonotonicSubarrayV3(arr);
        // Для массива [1,1] самый длинный строго монотонный подмассив - любой элемент
        // Должен вернуть индексы одного элемента
        assertEquals(1, result[1] - result[0] + 1); // Длина должна быть 1
    }

    @Test
    void testLongDecreasingSequence() {
        int[] arr = {5, 4, 3, 2, 1, 2};
        int[] result = MonotonicSubarray.findLongestMonotonicSubarrayV3(arr);
        assertArrayEquals(new int[]{0, 4}, result); // [5,4,3,2,1] - строго убывает
    }

    @Test
    void testStrictlyIncreasing() {
        int[] arr = {1, 2, 3, 4, 2, 1};
        int[] result = MonotonicSubarray.findLongestMonotonicSubarrayV3(arr);
        assertArrayEquals(new int[]{0, 3}, result); // [1,2,3,4] - строго возрастает
    }

    @Test
    void testAllEqual() {
        int[] arr = {5, 5, 5, 5};
        int[] result = MonotonicSubarray.findLongestMonotonicSubarrayV3(arr);
        // В массиве из одинаковых элементов нет строго монотонных подмассивов длины > 1
        // Должен вернуть индексы одного элемента
        assertEquals(1, result[1] - result[0] + 1); // Длина должна быть 1
    }

    @Test
    void testSingleElementArray() {
        int[] arr = {42};
        int[] result = MonotonicSubarray.findLongestMonotonicSubarrayV3(arr);
        assertArrayEquals(new int[]{0, 0}, result);
    }

    @Test
    void testEmptyArray() {
        int[] arr = {};
        int[] result = MonotonicSubarray.findLongestMonotonicSubarrayV3(arr);
        assertArrayEquals(new int[]{0, 0}, result);
    }


    @Test
    void testLongIncreasingThenDecreasing() {
        int[] arr = {1, 2, 3, 4, 5, 4, 3, 2, 1};
        int[] result = MonotonicSubarray.findLongestMonotonicSubarrayV3(arr);
        // Самый длинный строго монотонный подмассив - вся последовательность
        // [1,2,3,4,5,4,3,2,1] не является строго монотонной, но [1,2,3,4,5] или [5,4,3,2,1] - да
        assertTrue(result[1] - result[0] + 1 >= 5); // Должен найти подмассив длины хотя бы 5
        assertTrue(isStrictlyMonotonic(arr, result[0], result[1]));
    }

    // Вспомогательный метод для проверки строгой монотонности
    private boolean isStrictlyMonotonic(int[] arr, int start, int end) {
        if (start == end) return true; // Один элемент всегда монотонен

        boolean increasing = arr[start + 1] > arr[start];

        for (int i = start + 1; i <= end; i++) {
            if (increasing) {
                if (arr[i] <= arr[i - 1]) return false;
            } else {
                if (arr[i] >= arr[i - 1]) return false;
            }
        }
        return true;
    }
}