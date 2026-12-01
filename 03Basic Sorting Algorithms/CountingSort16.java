public class CountingSort16 {
    public static void countingSort(int arr[]){
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            largest=Math.max(largest, arr[i]);
        }

        int count[]=new int[largest+1];
        for(int i=0;i<arr.length;i++){
            count[arr[i]]++;
        }

        for(int i=0;i<count.length;i++){
            System.out.print(count[i]+" ");
        }
    }
    public static void main(String args[]){
        int arr[]={1,4,1,3,2,4,3,7};
        countingSort(arr);

    }
    
}
