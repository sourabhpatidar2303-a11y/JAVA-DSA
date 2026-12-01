public class BacktraInArrays {
    public static void FillArray(int arr[],int i){
        if(i==arr.length){
            return;
        }
        arr[i]=i+1;
        FillArray(arr, i+1);
        arr[i]=arr[i]-2;
    }
    public static void main(String args[]){
        int n=5;
        int arr[]=new int[5];
        FillArray(arr, 0);
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }

    }
}
