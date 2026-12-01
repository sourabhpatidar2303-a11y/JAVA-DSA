public class leetcode00 {
    public static void addToNumAndFindSum(int nums[],int targets){
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]+nums[j]==targets){
                    System.out.println("("+i+","+j+")");                  
                }
            }
            break;
        }


    }
    public static void main(String args[]){
        int nums[]={4,5,6,3};
        int targets=9;
        addToNumAndFindSum(nums, targets);
    }
    
}
