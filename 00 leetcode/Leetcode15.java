public class Leetcode15 {
    public static void unionArray(int nums1[],int nums2[]){
        int n=nums1.length;
        int m=nums2.length;
        int newArray[]=new int[n+m];
        for(int i=0;i<n;i++){
            newArray[i]=nums1[i];
            if(i<m){ 
                newArray[n+i]=nums2[i];
            }
        }

        int count[]=new int[newArray.length];
        for(int i=0;i<newArray.length;i++){
            count[newArray[i]]++;
        }

        for(int i=0;i<count.length;i++){
            if(count[i]!=0){
                System.out.print(i+" ");
            }
        }

    }
    public static void main(String[] args) {
        int nums1[]={1,2,3,4,5};
        int nums2[]={1,2,7};
        unionArray(nums1, nums2);

    }
}