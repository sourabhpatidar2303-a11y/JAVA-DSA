public class Leetcode12 {
    public static void main(String[] args) {
        int nums[]={1,1,2};
        int n=nums.length;
        int newNums[]=new int[n];
        int pointer=nums[0];
        int k=1;
        int index=0;
        for(int i=0;i<n;i++){
            if(pointer!=nums[i]){
                newNums[index]=pointer;
                pointer=nums[i];
                k++;
                index++;
            }
            if(pointer==nums[n-1]){
                newNums[index]=pointer;
            }
        }
        for(int i=0;i<newNums.length;i++){
            System.out.print(newNums[i]+",");
        }
        System.out.println(k);
        

    }
    
}
