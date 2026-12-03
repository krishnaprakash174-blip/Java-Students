import java.util.LinkedList;
import java.util.Queue;

public class FirstNonRepeatingStream {
    public static String findFirstNonRepeating(String stream) {
        int[] charCount = new int[26];

        Queue<Character> queue = new LinkedList<>();
        StringBuilder result = new StringBuilder();

        for(char ch : stream.toCharArray()) {
            queue.offer(ch);
            charCount[ch - 'a']++;

            while(!queue.isEmpty() && charCount[queue.peek() - 'a'] > 1) {
                queue.poll();
            }

            if(queue.isEmpty()) {
                result.append('#');
            } else {
                result.append(queue.peek());
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String stream = "aabc";
        System.out.println("Stream: " + stream);
        System.out.println("Output: " + findFirstNonRepeating(stream));
    }
}
