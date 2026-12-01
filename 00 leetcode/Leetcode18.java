public class Leetcode18 {
    public static void subarraySum(int nums[],int k){
        if(k==0){
            System.out.println(1);
        }
        int n=nums.length;
        int prefix[]=new int[n];
        prefix[0]=nums[0];
        for(int i=1;i<n;i++){
            prefix[i]=prefix[i-1]+nums[i];
        }
        
        int ans=0;
        for(int i=0;i<prefix.length;i++){
            if(prefix[i]%k==0){
                ans=i+1;
                break;
            }
        }
        System.out.println(ans);

    }
    public static void main(String[] args) {
        int nums[]={1,2,3};
        int k=3;
        subarraySum(nums,k);
    
    }
    
}
