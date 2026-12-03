import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class PalindromeList {
    public static <T> boolean isPalindrome(List<T> list) {
        if(list == null) {
            return false;
        }

        int left = 0;
        int right = list.size() -1;

        while(left < right) {
            if(!Objects.equals(list.get(left), list.get(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 2, 1));
        ArrayList<String> words = new ArrayList<>(Arrays.asList("java", "code", "python"));

        System.out.println(numbers + " is palindrome? " + isPalindrome(numbers));
        System.out.println(words + " is palindrome? " + isPalindrome(words));
    }
}
