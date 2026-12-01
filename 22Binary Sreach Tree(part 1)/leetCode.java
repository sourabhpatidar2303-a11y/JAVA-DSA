import java.util.*;

public class leetCode {
    public static void main(String[] args) {
        Integer nums[] = {5,8,9};
        Arrays.sort(nums,Collections.reverseOrder());
        int n=nums.length;
        if(n<3){
            //return nums[0];
            System.out.println(nums[0]);
        }
        int i=n-1;
        int k=1;
        while (i>=1) {
            if(nums[i]!=nums[i-1]){
                k++;
            }
            i--;
            if(k==3){
                //return nums[i];
                break;
            } 
        }
        if(k<3){
            //return nums[0]; 
        }
        //System.out.println(nums[i]);
    }
}
