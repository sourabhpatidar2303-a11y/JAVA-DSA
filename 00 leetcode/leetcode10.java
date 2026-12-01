import java.util.Arrays;

public class leetcode10 {
    public static int secondLargest(int nums[]){
         Arrays.sort(nums);
        for(int i=nums.length-1;i>0;i--){
            if(nums[i]!=nums[i-1]){
                return nums[i-1];
            }   
        }
        return -1;


    }
    public static void main(String[] args) {
        int nums[]={10,10,10};   
        int ans=secondLargest(nums); 
        System.out.println(ans);
    }
    
}
