import java.util.ArrayList;
import java.util.Arrays;

public class RemoveElements {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(1, 3, 4, 6, 7, 9, 10, 12));

        for(int i = numbers.size() -1; i >= 0; i--) {
            if(numbers.get(i) % 3 == 0) {
                numbers.remove(i);
            }
        }

        System.out.println(numbers);
    }
}
