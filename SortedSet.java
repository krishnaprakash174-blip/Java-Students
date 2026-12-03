import java.util.*;

public class SortedSet {
    public static void main(String[] args) {
        Set<Integer> employeeIds = new TreeSet<>();

        employeeIds.add(1045);
        employeeIds.add(1018);
        employeeIds.add(1015);
        employeeIds.add(1036);

        System.out.println("Employee IDs in ascending order:");
        for (int id : employeeIds) {
            System.out.println(id);
        }
    }    
}
