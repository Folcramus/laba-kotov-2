public class BackspaceCompare {

    public static boolean compareStrings(String s1, String s2) {
        return processString(s1).equals(processString(s2));
    }

    private static String processString(String str) {
        StringBuilder result = new StringBuilder();

        for (char c : str.toCharArray()) {
            if (c == '#') {
                if (result.length() > 0) {
                    result.deleteCharAt(result.length() - 1);
                }
            } else {
                result.append(c);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println("'ab#c' и 'ad#c': " + compareStrings("ab#c", "ad#c")); // true
        System.out.println("'ab##' и 'c#d#': " + compareStrings("ab##", "c#d#")); // true
        System.out.println("'a#c' и 'b': " + compareStrings("a#c", "b")); // false
        System.out.println("'######abc' и '#abc': " + compareStrings("######abc", "#abc")); // true
    }
}