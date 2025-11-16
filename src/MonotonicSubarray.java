import java.util.*;
public class MonotonicSubarray {

    public static int[] findLongestMonotonicSubarray(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[]{0, 0};
        }

        if (arr.length == 1) {
            return new int[]{0, 0};
        }

        int maxStart = 0;
        int maxEnd = 0;
        int maxLength = 1;

        int currentStart = 0;
        int currentLength = 1;

        for (int i = 1; i < arr.length; i++) {
            // Проверяем, продолжается ли текущая монотонная последовательность
            if (i > currentStart + 1) {
                boolean continuesTrend = false;

                // Проверяем, продолжается ли возрастающая последовательность
                if (arr[i] > arr[i - 1] && arr[i - 1] > arr[i - 2]) {
                    continuesTrend = true;
                }
                // Проверяем, продолжается ли убывающая последовательность
                else if (arr[i] < arr[i - 1] && arr[i - 1] < arr[i - 2]) {
                    continuesTrend = true;
                }

                if (continuesTrend) {
                    currentLength++;
                } else {
                    // Начинаем новую последовательность
                    currentStart = i - 1;
                    currentLength = 2;
                }
            } else {
                // Для последовательностей длины 2 просто проверяем монотонность
                if (arr[i] != arr[i - 1]) {
                    currentLength = 2;
                } else {
                    currentStart = i;
                    currentLength = 1;
                }
            }

            // Обновляем максимальную последовательность
            if (currentLength > maxLength) {
                maxLength = currentLength;
                maxStart = currentStart;
                maxEnd = i;
            }

            // Если последовательность прервана (равные элементы), начинаем заново
            if (arr[i] == arr[i - 1]) {
                currentStart = i;
                currentLength = 1;
            }
        }

        return new int[]{maxStart, maxEnd};
    }

    // Альтернативная, более надежная реализация
    public static int[] findLongestMonotonicSubarrayV2(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[]{0, 0};
        }

        int maxStart = 0;
        int maxEnd = 0;
        int maxLength = 1;

        int start = 0;

        for (int i = 1; i < arr.length; i++) {
            // Проверяем, нарушена ли строгая монотонность
            if (i == start + 1) {
                // Для пары элементов просто проверяем, что они не равны
                if (arr[i] == arr[i - 1]) {
                    start = i;
                }
            } else if (i > start + 1) {
                // Для трех и более элементов проверяем направление тренда
                boolean wasIncreasing = arr[i - 1] > arr[i - 2];
                boolean continuesIncreasing = arr[i] > arr[i - 1];
                boolean continuesDecreasing = arr[i] < arr[i - 1];

                // Если направление изменилось или элементы равны, начинаем новую последовательность
                if ((wasIncreasing && !continuesIncreasing) ||
                        (!wasIncreasing && !continuesDecreasing) ||
                        arr[i] == arr[i - 1]) {
                    start = i - 1;
                }
            }

            // Вычисляем текущую длину
            int currentLength = i - start + 1;

            // Обновляем максимум
            if (currentLength > maxLength) {
                maxLength = currentLength;
                maxStart = start;
                maxEnd = i;
            }
        }

        return new int[]{maxStart, maxEnd};
    }

    // Самая простая и надежная реализация - перебор всех подмассивов
    public static int[] findLongestMonotonicSubarrayV3(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[]{0, 0};
        }

        int maxStart = 0;
        int maxEnd = 0;
        int maxLength = 1;

        for (int i = 0; i < arr.length; i++) {
            // Проверяем все возможные подмассивы, начинающиеся с i
            for (int j = i + 1; j < arr.length; j++) {
                if (isStrictlyMonotonic(arr, i, j) && (j - i + 1) > maxLength) {
                    maxLength = j - i + 1;
                    maxStart = i;
                    maxEnd = j;
                }
            }
        }

        return new int[]{maxStart, maxEnd};
    }

    // Вспомогательный метод для проверки строгой монотонности подмассива
    private static boolean isStrictlyMonotonic(int[] arr, int start, int end) {
        if (end - start < 1) return true;

        // Определяем направление по первым двум элементам
        boolean increasing = arr[start + 1] > arr[start];

        for (int i = start + 1; i <= end; i++) {
            if (increasing) {
                // Проверяем строгое возрастание
                if (arr[i] <= arr[i - 1]) {
                    return false;
                }
            } else {
                // Проверяем строгое убывание
                if (arr[i] >= arr[i - 1]) {
                    return false;
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {
        // Тестируем все три реализации

        int[] arr1 = {2, 7, 5, 4, 4, 3};
        int[] result1 = findLongestMonotonicSubarrayV3(arr1);
        System.out.println("[2,7,5,4,4,3] → (" + result1[0] + ", " + result1[1] + ")");

        int[] arr2 = {1, 1};
        int[] result2 = findLongestMonotonicSubarrayV3(arr2);
        System.out.println("[1,1] → (" + result2[0] + ", " + result2[1] + ")");

        int[] arr3 = {5, 4, 3, 2, 1, 2};
        int[] result3 = findLongestMonotonicSubarrayV3(arr3);
        System.out.println("[5,4,3,2,1,2] → (" + result3[0] + ", " + result3[1] + ")");

        int[] arr4 = {1, 2, 3, 4, 5, 4, 3, 2, 1};
        int[] result4 = findLongestMonotonicSubarrayV3(arr4);
        System.out.println("[1,2,3,4,5,4,3,2,1] → (" + result4[0] + ", " + result4[1] + ")");
    }
}