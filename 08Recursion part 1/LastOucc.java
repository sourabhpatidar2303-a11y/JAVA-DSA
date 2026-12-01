public class LastOucc {
    public static int findLastIndexOfKey(int arr[],int key,int i){
        if(i==-1){
            return i;
        }
        if(arr[i]==key){
            return i;
        }

        return findLastIndexOfKey(arr, key, i-1);

    }
    public static void main(String[] args) {
        int arr[]={5,3,6,9,10,2};
        int key=5;
        System.out.println(findLastIndexOfKey(arr, key, arr.length-1));

    }
    
}
