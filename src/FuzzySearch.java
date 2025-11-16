import java.util.*;

public class FuzzySearch {

    public static List<String> fuzzySearch(String input, List<String> dataSet) {
        if (input == null || input.isEmpty() || dataSet == null || dataSet.isEmpty()) {
            return new ArrayList<>();
        }

        String[] searchTerms = input.toLowerCase().split("\\s+");
        List<String> result = new ArrayList<>();

        for (String contact : dataSet) {
            if (contact == null) continue;

            String[] contactWords = contact.toLowerCase().split("\\s+");

            // Проверяем, что все поисковые термины содержатся в словах контакта
            boolean allTermsFound = true;
            for (String term : searchTerms) {
                boolean termFound = false;
                for (String word : contactWords) {
                    if (word.contains(term)) {
                        termFound = true;
                        break;
                    }
                }
                if (!termFound) {
                    allTermsFound = false;
                    break;
                }
            }

            if (allTermsFound) {
                result.add(contact);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        // Тестовые примеры
        List<String> contacts = Arrays.asList(
                "John Smith", "Mike Marley", "Hillary Cosplay", "Mark Johnson"
        );

        System.out.println("Поиск 'Joh': " + fuzzySearch("Joh", contacts));
        System.out.println("Поиск 'm John': " + fuzzySearch("m John", contacts));

        List<String> contacts2 = Arrays.asList(
                "John Smith", "Mike Marley", "Hillary Cosplay", "Mark Johnson",
                "Kamil Englo", "Mjohn Kengsman", "Mjohn Keng"
        );
        System.out.println("Поиск 'keng': " + fuzzySearch("keng", contacts2));
    }
}