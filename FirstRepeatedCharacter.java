import java.util.HashSet;

public class FirstRepeatedCharacter {
    public static void main(String[] args) {
        String input = "programming";
        Character result = findFirstRepeatedChar(input);

        if(result != null) {
            System.out.println("First repeated character: " + result);
        } else {
            System.out.println("No repeated characters found.");
        }
    }

    public static Character findFirstRepeatedChar(String str) {
        Set<Character> seen = new HashSet<>();

        for(char ch : str.toCharArray()) {
            if(!seen.add(ch)) {
                return ch;
            }
        }
        return null;
    }
}
