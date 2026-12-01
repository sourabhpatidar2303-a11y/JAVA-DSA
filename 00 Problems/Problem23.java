public class Problem23 {
    public static int binarySearch(int numbers[],int key){
        int first=0, last=numbers.length-1;
        while (last>=first){
            
            int mid=(first+last)/2;

            if(numbers[mid]==key){
                return mid;
            }
            if(numbers[mid]>key){
                last=mid-1;
            }
            if(numbers[mid]<key){
                first=mid+1;
            }
        }
        return -1;

    }
    public static void main(String args[]){
        int numbers[]={2,4,6,8,10,12,14};
        int key=10;
        int ans=binarySearch(numbers,key);
        System.out.println("The index of key is:"+ans);
    }
    
}
