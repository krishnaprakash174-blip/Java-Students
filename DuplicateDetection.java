import java.util.HashSet;
import java.util.Set;

public class DuplicateDetection {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 20, 40, 10, 50, 20};

        findDuplicates(numbers);
    }

    public static void findDuplicates(int[] arr) {
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();

        for(int num : arr) {
            if(!seen.add(num)) {
                duplicates.add(num);
            }
        }
        System.out.println("Duplicate numbers: " + duplicates);
    }
}
