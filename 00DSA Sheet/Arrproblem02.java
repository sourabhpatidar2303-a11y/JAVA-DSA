import java.util.*;
public class Arrproblem02 {
    public static void findMissingAndRepeatedValues(int arr[][]){
        int largest=0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                largest=Math.max(largest,arr[i][j]);
            }
        }

        int count[]=new int[largest+1];
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                count[arr[i][j]]++;
            }
        }

        for(int i=1;i<count.length;i++){
            if(count[i]==0){
                System.out.print("("+i+",");
            }
            else if(count[i]==2){
                System.out.print(i+")");
            }
        }
       
    }

    public static void main(String[] args) {
        int arr[][]={{1,3},{2,2}};
        findMissingAndRepeatedValues(arr);

        
    }
    
}
