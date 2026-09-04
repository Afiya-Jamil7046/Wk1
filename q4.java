import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeatingChar {

    static char findFirstNonRepeatingChar(String text) {
        Map<Character, Integer> frequency = new LinkedHashMap<>();

        for (char c : text.toCharArray()) {
            frequency.put(c, frequency.getOrDefault(c, 0) + 1);
        }

        for (char c : text.toCharArray()) {
            if (frequency.get(c) == 1) {
                return c;
            }
        }

        return '\0'; // sentinel meaning "not found"
    }

    public static void main(String[] args) {
        String[] inputs = {"swiss", "aabbcc"};

        for (String text : inputs) {
            char result = findFirstNonRepeatingChar(text);
            if (result != '\0') {
                System.out.println("First Non-Repeating Character: '" + result + "'");
            } else {
                System.out.println("No Non-Repeating Character Found");
            }
        }
    }
}