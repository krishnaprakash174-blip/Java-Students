import java.util.*;

public class UnionOperation {
    public static void main(String[] args) {
        Set<Integer> set1 = new HashSet<>();
        set1.add(10);
        set1.add(20);
        set1.add(30);

        Set<Integer> set2 = new HashSet<>();
        set2.add(30);
        set2.add(40);
        set2.add(50);

        Set<Integer> unionSet = new HashSet<>();

        for(Integer element : set1) {
            unionSet.add(element);
        }

        for(Integer element : set2) {
            unionSet.add(element);
        }

        System.out.println("Set 1: " + set1);
        System.out.println("Set 2: " + set2);
        System.out.println("Union: " + unionSet);
    }    
}