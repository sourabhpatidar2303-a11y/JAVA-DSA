public class CheckArrIsSort {
    public static boolean arrSortOrNot(int arr[],int a,int b){
        if(arr.length<2){
            return true;
        }
        if(a==1 && b==0){
            if(arr[a]>arr[b]){
                return true;
            } else{
               return false;   
            }
        }
        boolean ans=arrSortOrNot(arr, a-1, b-1);
        if(ans && arr[a]>arr[b]){
            return true;
        } else{
            return false;
        }
    }
    public static void main(String[] args) {
        int arr[]={2,1};
        int n=arr.length;
        int a=n-1;
        int b=n-2;
        boolean ans=arrSortOrNot(arr,a,b);
        System.out.println(ans);

    }
    
}
