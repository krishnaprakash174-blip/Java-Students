import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CommonElement {
    public static void main(String[] args) {
        List<Integer> list1 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 2));
        List<Integer> list2 = new ArrayList<>(Arrays.asList(3, 4, 5, 6, 7, 4));

        List<Integer> common = findCommonElements(list1, list2);
        System.out.println("Common elements: " + common);
    }
    
    public static <T> List<T> findCommonElements(List<T> list1, List<T> list2) {
        Set<T> set1 = new HashSet<>(list1);
        Set<T> resultSet = new HashSet<>();

        for (T item : list2) {
            if(set1.contains(item)) {
                resultSet.add(item);
            }
        }

        return new ArrayList<>(resultSet);
    }
}
