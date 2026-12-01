public class Leetcode06 {
    public static void main(String[] args) {
        int nums[]={1,1};
        int n = nums.length;
        int[] count = new int[n+1];
        int[] result = new int[2]; // result[0] = duplicate, result[1] = missing

        for (int x : nums) {
            count[x]++;
        }

        for (int i = 1; i <= n; i++) {
           if (count[i] == 2) result[0] = i;
           if (count[i] == 0) result[1] = i;
        }

        for(int i=0;i<result.length;i++){
            System.out.println(result[i]);
        }
    }
}
        // int largest=Integer.MIN_VALUE;
        // for(int i=0;i<nums.length;i++){
        //     largest=Math.max(largest, nums[i]);
        // }

        // int count[]=new int[largest+1];
        // for(int i=0;i<nums.length;i++){
        //     count[nums[i]]++;
        // }
        // int max=0;
        // for(int i=0;i<count.length;i++){
        //     max=Math.max(max, count[i]); 
        // }

        // int newNums[]=new int[max];
        // for(int i=0;i<newNums.length;i++){
        //     newNums[i]=max+i;
        // }

        // for(int i=0;i<newNums.length;i++){
        //     System.out.println(newNums[i]);
        // }




    //     int n=nums.length;
    //     int newNums[]=new int[2];
    //     int pointer=1;
    //     if(nums[0]!=pointer){
    //             newNums[0]=nums[0];
    //             newNums[1]=nums[0]-1;
    //         }
    //     for(int i=1;i<n;i++){
    //         // if(nums[0]!=pointer){
    //         //     newNums[0]=nums[0];
    //         //     newNums[1]=nums[0]-1;
    //         // }
    //         if(nums[i]!=pointer){
    //             newNums[0]=pointer-1;
    //             newNums[1]=pointer;
    //         }
    //         pointer++;
    //     }
    //     for(int i=0;i<newNums.length;i++){
    //         System.out.println(newNums[i]);
    //     }

        
    // }
    

