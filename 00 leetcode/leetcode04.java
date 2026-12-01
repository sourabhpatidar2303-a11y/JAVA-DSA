public class leetcode04 {
    public static void main(String[] args) {
        int nums[]={1,2,3,4,4,3,2,1};
        int n=nums.length;
        int newNums[]=new int[n];
        for(int i=0;i<n/2;i++){
            if(i==0){
                newNums[i]=nums[i];
                newNums[i+1]=nums[n/2+i];
            } else{
                newNums[(int)Math.pow(2, i)]=nums[i];
                newNums[((int)Math.pow(2, i))+1]=nums[n/2+i];
            }
            
        }
        for(int i=0;i<newNums.length;i++){
            System.out.print(newNums[i]+",");
        }


    }
    
}
