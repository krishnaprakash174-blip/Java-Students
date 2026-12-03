import java.util.ArrayList;
import java.util.Arrays;

public class RemoveDuplicates {
    public static ArrayList<Integer> removeDuplicates(ArrayList<Integer> list) {
        ArrayList<Integer> uniqueList = new ArrayList<>();

        for(Integer item : list) {
            if(!uniqueList.contains(item)) {
                uniqueList.add(item);
            }
        }

        return uniqueList;
    }
    
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(10, 20, 10, 30, 40, 20, 50));

        ArrayList<Integer> result = removeDuplicates(numbers);
        System.out.println("List without duplicates: " + result);
    }
}