import java.util.HashSet;
import java.util.Set;
public class UniqueCharacters {
    public static void main(String[] args) {
        String input = "programming";
        Set<Character> uniqueChars = new HashSet<>();

        for (char c : input.toCharArray()) {
            uniqueChars.add(c);
        }

        System.out.println("Original String: " + input);
        System.out.println("Unique Characters: " + uniqueChars);
    }
}
