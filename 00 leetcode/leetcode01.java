import java.util.Arrays;

public class leetcode01 {
    public static int findMedianSortedArrays(int num1[],int num2[]){
        //great a new newarray;
        int newNum[]=new int[num1.length+num2.length];
        for(int i=0;i<num1.length;i++){
            newNum[i]=num1[i];
        }
        // for(int i=num1.length;i<newNum.length;i++){
        //     newNum[i]=num2[i];
        // }
        for(int i=0;i<num2.length;i++){
            newNum[num1.length+i]=num2[i];
        }

        Arrays.sort(newNum);

        //find the median;
        if(newNum.length%2==0){
            int median=newNum.length/2;
            float ans=(float)(newNum[median]+newNum[median-1])/2;
            System.out.println("The median of this two array is:"+ans);
        }
        else{
            int median=(newNum.length-1)/2;
            System.out.println("The median of this two array is:"+newNum[median]);
        }
        return 0;

     

    }
    public static void main(String args[]){
        int num1[]={1,3};
        int num2[]={2};
        findMedianSortedArrays(num1,num2);
    } 
    
}
