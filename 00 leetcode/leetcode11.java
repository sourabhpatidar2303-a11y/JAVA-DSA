public class leetcode11 {
    public static boolean returnans(int nums[]){
        int n=nums.length;
        for(int i=0;i<n-1;i++){
            if(nums[i]>nums[i+1]){
                return false;
            }
        }
        return true;

    }
    public static void main(String[] args) {
        int nums[]={1,2,3};
        int n=nums.length;
        boolean ans0=returnans(nums);
        if(ans0==false){
            int largest=Integer.MIN_VALUE;
            int smallest=Integer.MAX_VALUE;
            for(int i=0;i<n;i++){
                largest=Math.max(largest, nums[i]);
                smallest=Math.min(smallest, nums[i]);
            }
            // boolean ans=false;
            for(int i=0;i<n-1;i++){
                if(largest==nums[i]&&smallest==nums[i+1]){
                ans0=true;
                }
            }
            System.out.println(ans0);
        } else{
            System.out.println(ans0);
        }        
    }
}

