public class leetcode08 {
    public static void main(String[] args) {
        int nums[]={1,1};
        int n=nums.length;
        int count[]=new int[n+1];
        for (int x : nums) {
            count[x]++;
        }
        int max=0;
        for(int i=0;i<count.length;i++){
            if(count[i]>=2){
                max+=count[i];
            }
        }
        // System.out.println(max);
        int newNums[]=new int[max/2];
        int index=0;
        for(int i=1;i<count.length;i++){
            if(count[i]==0){
                newNums[index]=i;
                index++;
            }
        }

        for(int i=0;i<newNums.length;i++){
            System.out.println(newNums[i]);
        }
        


    }
    
}
