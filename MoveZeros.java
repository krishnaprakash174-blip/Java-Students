import java.util.ArrayList;
import java.util.Arrays;

public class MoveZeros {
    public static void moveZerosToEnd(ArrayList<Integer> list) {
        int insertPos = 0;

        for(int i = 0; i < list.size(); i++) {
            if(list.get(i) != 0) {
                list.set(insertPos, list.get(i));
                insertPos++;
            }
        }

        while(insertPos < list.size()) {
            list.set(insertPos, 0);
            insertPos++;
        }
    }
    
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(0, 1, 0, 3, 12));
        moveZerosToEnd(numbers);
        System.out.println(numbers);
    }
}