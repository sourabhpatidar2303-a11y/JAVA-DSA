import java.util.ArrayList;
import java.util.List;

public class leetcode09 {
    public static void main(String[] args) {
        int nums[]={4,3,2,7,8,2,3,1};
        int n = nums.length;
    int[] count = new int[n + 1];

    for (int num : nums) {
        count[num]++;
    }

    List<Integer> result = new ArrayList<>();

    for (int i = 1; i <= n; i++) {
        if (count[i] == 0) {
            result.add(i);
        }
    }

   
    }
    
}
