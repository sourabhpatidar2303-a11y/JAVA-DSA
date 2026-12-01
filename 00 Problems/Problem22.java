import java.util.*;
public class Problem22 {
    public static int getLargest(int numbers[]){
        int largest=Integer.MIN_VALUE; //-infiniity
        int smallest=Integer.MAX_VALUE; //+infinity
        for(int i=0;i<numbers.length;i++){
            if(numbers[i]>=largest){
                largest=numbers[i];
            }
            if(numbers[i]<=smallest){
                smallest=numbers[i];
            }
        }
        System.out.println("smallest number in array:"+smallest);
        return largest;
    }
    public static void main(String args[]){
        int numbers[]={1,2,6,12,5};
        int largestNo=getLargest(numbers);
        System.out.println("largest number in array is:"+largestNo);

    }
    
}
