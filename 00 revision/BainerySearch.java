public class BainerySearch{
    public static int bainaerySear(int arr[],int start,int end,int key){
        if(start>end){
            return -1;
        }
        int mid=(start+end)/2;
        if(arr[mid]==key){
            return mid;
        } else if(arr[mid]>key){
            return bainaerySear(arr, start, mid-1, key);
        } else{
            return bainaerySear(arr, mid+1, end, key);
        }
        
    }
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10,12,14};
        int key=12;
        int ans=bainaerySear(arr,0,arr.length-1,key);
        System.out.println(ans);

    }
}