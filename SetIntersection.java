import java.util.*;

public class SetIntersection {
    public static void main(String[] args) {
        Set<Integer> set1 = new HashSet<>();
        set1.add(1);
        set1.add(2);
        set1.add(3);
        set1.add(4);

        Set<Integer> set2 = new HashSet<>();
        set2.add(3);
        set2.add(4);
        set2.add(5);
        set2.add(6);

        Set<Integer> commonElements = findIntersection(set1, set2);
        System.out.println("Common elements: " + commonElements);
    }

    public static <T> Set<T> findIntersection(Set<T> set1, Set<T> set2) {
        Set<T> smallerSet = (set1.size() <= set2.size()) ? set1 : set2;
        Set<T> largerSet = (set1.size() <= set2.size()) ? set2 : set1;

        Set<T> intersection = new HashSet<>();

        for(T element : smallerSet) {
            if(largerSet.contains(element)) {
                intersection.add(element);
            }
        }
        return intersection;
    }
}