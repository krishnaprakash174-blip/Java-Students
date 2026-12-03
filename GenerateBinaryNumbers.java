import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class GenerateBinaryNumbers {
    public static List<String> generateBinary(int n) {
        List<String> result = new ArrayList<>();
        if(n <= 0) {
            return result;
        }
        Queue<String> queue = new LinkedList<>();

        queue.add("1");

        for(int i = 0; i < n; i++) {
            String current = queue.poll();
            result.add(current);

            queue.add(current + "0");
            queue.add(current + "1");
        }
        return result;
    }

    public static void main(String[] args) {
        int n = 6;
        List<String> binaryNumbers = generateBinary(n);
        System.out.println("Binary numbers from 1 to " + n + ":");
        System.out.println(String.join(" ", binaryNumbers));
    }
}