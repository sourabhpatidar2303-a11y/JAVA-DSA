import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class commen {
    public static void main(String[] args) {
       int nums[] = {1,0,1,1};
       int k=1;
       int arr[][]=new int[nums.length][2];
        for(int i=0;i<nums.length;i++){
            arr[i][0]=i;
            arr[i][1]=nums[i];
        }
        Arrays.sort(arr,Comparator.comparingDouble(o -> o[1]));
        ArrayList<Integer>a=new ArrayList<>();
        for(int i=0;i<nums.length-1;i++){
            if(arr[i][1]==arr[i+1][1]){
                a.add(arr[i][0]);
                a.add(arr[i+1][0]);  
            }
        }
        int min=Integer.MAX_VALUE ;
        int n=a.size();
        for(int i=0;i<n;i++){
            int diff=Math.abs(a.get(i)-a.get(i+1));
            min=Math.min(min, diff);
            i++;
        }
        System.out.println(min);
        // if(Math.abs(a.get(0)-a.get(1))<=k){
        //     System.out.println("true");
        // }else{
        //     System.out.println("false");
        // }
        // System.out.println(a);
        if(min<=k){
            System.out.println("true");
        }else{
            System.out.println("false");
        }
    }
    
}
