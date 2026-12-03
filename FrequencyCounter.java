import java.util.ArrayList;
import java.util.Arrays;

public class FrequencyCounter {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 10, 30, 20, 10, 40));
        int n = list.size();
        
        boolean[] visited = new boolean[n];

        for(int i = 0; i < n; i++) {
            if(visited[i]) {
                continue;
            }

            int count = 1;
            for(int j = i + 1; j < n; j++) {
                if(list.get(i).equals(list.get(j))) {
                    visited[j] = true;
                    count++;
                }
            }
            System.out.println(list.get(i) + " -> " + count);
        }
    }    
}
