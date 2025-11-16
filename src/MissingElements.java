import java.util.*;

public class MissingElements {

    public static List<Integer> findMissingElements(List<Integer> list1, List<Integer> list2) {
        List<Integer> result = new ArrayList<>();

        if (list1 == null || list1.isEmpty()) {
            return result;
        }

        if (list2 == null || list2.isEmpty()) {
            return new ArrayList<>(list1);
        }

        int i = 0, j = 0;

        while (i < list1.size() && j < list2.size()) {
            int elem1 = list1.get(i);
            int elem2 = list2.get(j);

            if (elem1 < elem2) {
                result.add(elem1);
                i++;
            } else if (elem1 > elem2) {
                j++;
            } else {
                // Элементы равны - пропускаем
                i++;
                j++;
            }
        }

        // Добавляем оставшиеся элементы из list1
        while (i < list1.size()) {
            result.add(list1.get(i));
            i++;
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println("[1,2,3] и [3,4]: " + findMissingElements(
                Arrays.asList(1, 2, 3), Arrays.asList(3, 4))); // [1, 2]

        System.out.println("[1,2,3] и [1,2,3]: " + findMissingElements(
                Arrays.asList(1, 2, 3), Arrays.asList(1, 2, 3))); // []

        System.out.println("[1,2,3] и [4,5,6]: " + findMissingElements(
                Arrays.asList(1, 2, 3), Arrays.asList(4, 5, 6))); // [1, 2, 3]
    }
}