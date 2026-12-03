import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RotateList {
    public static <T> void rotateRight(List<T> list, int k) {
        if(list == null || list.size() <= 1) {
            return;
        }

        int n = list.size();
        k = k % n;
        if(k < 0) {
            k += n;
        }
        if (k == 0) {
            return;
        }

        reverse(list, 0, n -1);
        reverse(list, 0, k -1);
        reverse(list, k, n -1);
    }

    private static <T> void reverse(List<T> list, int start, int end) {
        while(start < end) {
            T temp = list.get(start);
            list.set(start, list.get(end));
            list.set(end, temp);
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        int k = 2;

        rotateRight(numbers, k);
        System.out.println("Rotated List: " + numbers);
    }
}
