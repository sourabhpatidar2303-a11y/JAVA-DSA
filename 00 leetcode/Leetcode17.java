import java.lang.reflect.Array;
import java.util.Arrays;

public class Leetcode17 {
    public static void singleNumber(int nums[]){
        int n=nums.length;
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            largest=Math.max(largest, nums[i]);
        }
        
        int count[]=new int[largest+1];
        for(int i=0;i<n;i++){
            count[nums[i]]++;
        }

        for(int i=0;i<count.length;i++){
            if(count[i]==1){
                System.out.println(i);
            }
        }
    }

    public static void singleNumberr(int nums[]){
        Arrays.sort(nums);
        int n=nums.length;
        int count=0;
        int pointer=nums[0];
        int ans=0;
        for(int i=0;i<n;i++){
            if(nums[i]==pointer){
                count++;
            } else{
                if(count==1){
                    // System.out.println(nums[i-1]);
                    ans=nums[i-1];
                    break;
                } 
                pointer=nums[i];
                count=1;
            }
        }

        if(pointer==nums[n-1]){
            ans=pointer;
        }
        System.out.println(ans);

    }
    public static void main(String[] args) {
        int nums[]={1,1,2,3,2,4,4,5,1};
        singleNumberr(nums);
    }
    
}
