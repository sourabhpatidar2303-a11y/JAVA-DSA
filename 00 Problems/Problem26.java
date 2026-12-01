public class Problem26 {
    public static void sumOfSubArrays(int numbers[]){
        int sp=0;
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<numbers.length;i++){
            int start=i;    
            for(int j=i;j<numbers.length;j++){
                int end=j;
                int sumOfSubarrays=0;
                for(int k=start;k<=end;k++){
                    // System.out.print(numbers[k]+",");
                    sumOfSubarrays=sumOfSubarrays+numbers[k];
                }
                System.out.println(sumOfSubarrays);
                largest=Math.max(largest, sumOfSubarrays);
                sp++;
            }
        }
        System.out.println("largest value is:"+largest);
        System.out.println("total no. of subarrays is:"+sp);
    }
    public static void main(String args[]){
        int numbers[]={1,-2,6,-1,3};
        sumOfSubArrays(numbers);

    }
    
}
