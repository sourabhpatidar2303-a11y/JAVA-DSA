public class Leetcode14 {
    public static void moveZeroes(int nums[]){
        int n=nums.length;
        int pointer=0,couZero=0;
        for(int i=0;i<n;i++){
            if(nums[i]!=0){
                nums[pointer]=nums[i];
                pointer++;
            } else{
                couZero++;
            }
        }
        for(int i=n-1;i>n-1-couZero;i--){
            nums[i]=0;
        }
        
        for(int i=0;i<n;i++){
            System.out.print(nums[i]+" ");
        }

    }
    public static void main(String[] args) {
        int nums[]={0,0,1};
        moveZeroes(nums);
    }
    
}
