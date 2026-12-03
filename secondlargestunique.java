import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SecondLargestUnique {
    public static Integer findSecondLargest(List<Integer> numbers) {
        if(numbers == null || numbers.size() < 2) {
            return null;
        }

        Integer largest = null;
        Integer secondLargest = null;

        for(Integer num : numbers) {
            if(num == null) continue;

            if(largest == null || num > largest) {
                secondLargest = largest;
                largest = num;
            }
            else if(num < largest && (secondLargest == null || num > secondLargest)) {
                secondLargest = num;
            }
        }

        return secondLargest;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(10, 20, 4, 45, 99, 99));
        System.out.println("Second largest: " + findSecondLargest(list1));

        
        ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(5, 5, 5));
        System.out.println("Second largest: " + findSecondLargest(list2));
    }
}
