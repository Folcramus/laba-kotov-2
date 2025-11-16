import java.util.*;

public class WidthCalculator {

    public static List<Integer> calculateWidths(int parentWidth, List<Integer> childSpecs) {
        if (childSpecs == null || childSpecs.isEmpty()) {
            return new ArrayList<>();
        }

        List<Integer> result = new ArrayList<>();
        int fixedWidthSum = 0;
        int totalWeight = 0;

        // Считаем сумму фиксированных ширин и общий вес
        for (int spec : childSpecs) {
            if (spec > 0) {
                fixedWidthSum += spec;
            } else if (spec < 0) {
                totalWeight += Math.abs(spec);
            }
        }

        int remainingSpace = parentWidth - fixedWidthSum;

        // Распределяем оставшееся пространство
        for (int spec : childSpecs) {
            if (spec > 0) {
                result.add(spec);
            } else if (spec < 0) {
                int weight = Math.abs(spec);
                int width = (int) Math.round((double) weight / totalWeight * remainingSpace);
                result.add(width);
            } else {
                result.add(0); // Если спецификация равна 0
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int parentWidth = 100;
        List<Integer> childSpecs = Arrays.asList(50, -3, -2);

        List<Integer> widths = calculateWidths(parentWidth, childSpecs);
        System.out.println("Результат: " + widths);
    }
}