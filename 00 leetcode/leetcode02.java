public class leetcode02 {
    public static void addedNums(int nums[]){
        int n=2*nums.length;
        int newNums[]=new int[n];
        for(int i=0;i<nums.length;i++){
            newNums[i]=nums[i];
            newNums[i+nums.length]=nums[i];
        }
        for(int i=0;i<newNums.length;i++){
            System.out.print(newNums[i]+",");
        }
        int largest=Integer.MIN_VALUE;


    }
    public static void main(String[] args) {
        int nums[]={1,3,2,1};
        addedNums(nums);

    }

    
}
