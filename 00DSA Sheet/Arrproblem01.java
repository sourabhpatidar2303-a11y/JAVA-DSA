public class Arrproblem01 {
    public static void majorityElement(int nums[]){
        // find largest
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            largest=Math.max(largest, nums[i]);       
        }
        System.out.println("The largest element in nums array is:"+largest);

        // find count array
        int count[]=new int[largest+1];
        for(int i=0;i<nums.length;i++){
            count[nums[i]]++;
        }

        // find majority element
        int majority=Integer.MIN_VALUE;
        for(int i=0;i<count.length;i++){
            majority=Math.max(majority, count[i]);
        }

        // print majority element
        // System.out.println("The majority element is:"+nums[majority]);
        for(int i=0;i<count.length;i++){
            if(majority==count[i]){
                System.out.println("The majority element is:"+i);
                
            }
        }

    }
    public static void main(String args[]){
        int nums[]={2,3,4,5,6,3,4,5,3,2,2,3,3};
        majorityElement(nums);

    }
    
}
