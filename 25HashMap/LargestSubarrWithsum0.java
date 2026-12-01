import java.util.*;
public class LargestSubarrWithsum0 {
    public static void main(String[] args) {
        int arr[]={15,-2,2,-8,1,7,10};
        boolean ans=false ;
        HashMap<Integer,Integer>map=new HashMap<>();
         map.put(0, -1);
         int sum=0;
         int leng=Integer.MIN_VALUE;
         for(int j=0;j<arr.length;j++){
            sum+=arr[j];
            if(map.containsKey(sum)){
                leng=Math.max(leng, j-map.get(sum));
            }else{
                map.put(sum, j);
            }
         }
         System.out.println(leng);
    }
}
