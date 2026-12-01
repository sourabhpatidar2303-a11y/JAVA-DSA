public class FindKey {
    public static int findkey(int arr[],int key,int i){
        if(i==arr.length){
            return -1;
        }
        if(arr[i]==key){
            return i;
        }

        return findkey(arr, key, i+1);
    }
    public static void main(String[] args) {
        int arr[]={5,3,6,9,10,2,3};
        int key=5;
        System.out.println(findkey(arr, key, 0));
        
    }
    
}
