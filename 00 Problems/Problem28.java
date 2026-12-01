public class Problem28 {
    public static void kadanes(int arr[]){
        int largest=Integer.MIN_VALUE;
        int curr=0;
        for(int i=0;i<arr.length;i++){
            curr=curr+arr[i];
            if(curr<=0){
                curr=0;
            }
            largest=Math.max(largest, curr);
        }
        System.out.println(largest);

    }
    public static void main(String args[]){
        int arr[]={1,-2,6,-1,3};
        kadanes(arr);
    }
    
}
