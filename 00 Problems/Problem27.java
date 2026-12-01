public class Problem27 {
    public static void prefixSum(int arr[]){
        int maxSum=Integer.MIN_VALUE;
        int currSum=0;

        int prefixArray[]=new int[arr.length];
        prefixArray[0]=arr[0];
        for(int i=1;i<prefixArray.length;i++){
            prefixArray[i]=prefixArray[i-1]+arr[i];
        }

        for(int i=0;i<prefixArray.length;i++){
            int start=i;
            for(int j=i;j<prefixArray.length;j++){
                int end=j;
                if(start==0){
                  currSum=prefixArray[end];
                } else{
                    currSum=prefixArray[end]-prefixArray[start-1];
                }
               maxSum=Math.max(currSum, maxSum);
            }
        }
        System.out.println("largest sum is:"+maxSum);

    }
    public static  void main (String args[]){
        int arr[]={1,-2,6,-1,3};
        prefixSum(arr);
    }
}
