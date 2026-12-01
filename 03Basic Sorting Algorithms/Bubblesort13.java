import java.util.Arrays;

public class Bubblesort13 {
    public static void bubbleSort(int arr[]){
        for(int turn=0;turn<arr.length-1;turn++){
            int sp=0;
            for(int j=0;j<arr.length-1-turn;j++){
                if(arr[j]>arr[j+1]){
                //swap
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
                sp++;
                }    
            }
            if(sp==0){
                break;
            }
            System.out.println(sp);
        }    
    }

    public static void printSortArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String args[]){
        int arr[]={2,1,3,5,4};
        bubbleSort(arr);
        // Arrays.sort(arr,0,4);
        printSortArray(arr);
       
        

    } 
    
}
