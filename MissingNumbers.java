import java.util.ArrayList;
import java.util.List;

public class MissingNumbers {
    public static List<Integer> findMissingNumbers(int[] nums, int n) {
        boolean[] present = new boolean[n + 1];

        for(int num : nums) {
            if(num >= 1 && num <= n) {
                present[num] = true;
            }
        }

        List<Integer> missing = new ArrayList<>();
        for(int i = 1; i <= n; i++) {
            if(!present[i]) {
                missing.add(i);
            }
        }

        return missing;
    }

    public static void main(String[] args) {
        int[] nums = {4, 3, 2, 7, 8, 2, 3, 1};
        int n = 8;

        List<Integer> result = findMissingNumbers(nums, n);
        System.out.println("Missing numbers: " + result);
    }
}
