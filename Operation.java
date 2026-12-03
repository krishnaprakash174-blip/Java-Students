import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Operation {
    public static void main(String[] args) {
        Set<Integer> setA = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
        Set<Integer> setB = new HashSet<>(Arrays.asList(4, 5, 6, 7, 8));

        Set<Integer> difference = new HashSet<>(setA);

        difference.removeAll(setB);

        System.out.println("Set A: " + setA);
        System.out.println("Set B: " + setB);
        System.out.println("Difference (A - B): " + difference);
    }
}