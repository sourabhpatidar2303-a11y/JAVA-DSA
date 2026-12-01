public class MergeSort{
    public static void main(String[] args) {
        int arr[]={1,3,5};
        int nums[]={2,4,6};
        
        int i=0,j=0;
        int k=0;
        int temp[]=new int [arr.length+nums.length];
        while(i<arr.length&&j<nums.length){
            if(arr[i]<nums[j]){
                temp[k]=arr[i];
                i++;
            } else{
                temp[k]=nums[j];
                j++;
            } 
            k++;
        }
        
        while (j<nums.length) {
            temp[k++]=nums[j++];
        }

        for(int x=0;x<temp.length;x++){
            System.out.print(temp[x]+",");
            
        }
    }

}