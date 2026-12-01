import java.util.ArrayList;

public class FindSubSets {
    
    public static int findSubSets(int arr[],ArrayList<Integer> ans,int i,int k) {
        // Base case
        if (i == arr.length) {

            int sum = 0;

            for (int j = 0; j < ans.size(); j++) {
                sum += ans.get(j);
            }

            if (sum == k) {
                return ans.size();
            }

            return 0;
        }

        // Include current element
        ans.add(arr[i]);

        int include = findSubSets(arr, ans, i + 1, k);

        // Backtrack
        ans.remove(ans.size() - 1);

        // Exclude current element
        int exclude = findSubSets(arr, ans, i + 1, k);

        return Math.max(include, exclude);
    }
    public static void main(String args[]){
        String str="abc";
        //findSubSets(str,"",0);
        int arr[]={10, 5, 2, 7, 1, 9};
        System.out.println(findSubSets(arr, new ArrayList<>(), 0,15));

    }
    
}
