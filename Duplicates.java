import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;


public class Duplicates {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(Arrays.asList("Apple", "Banana", "Orange", "Cherry"));

        List<String> uniqueList = new ArrayList<>(new LinkedHashSet<>(list));

        System.out.println("Original List: " + list);
        System.out.println("Unique List: " + uniqueList);
    }    
}
