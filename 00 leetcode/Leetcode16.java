public class Leetcode16 {
    public static void missingNumber(int nums[]){
        int n=nums.length;
        int count[]=new int[n+1];
        for(int i=0;i<nums.length;i++){
            count[nums[i]]++;
        }
         for(int i=0;i<count.length;i++){
            if(count[i]==0){
                System.out.println(i);
            }
        }
    }
    public static void main(String[] args) {
        int nums[]={3,0,1};
        missingNumber(nums);

    }
    
}
