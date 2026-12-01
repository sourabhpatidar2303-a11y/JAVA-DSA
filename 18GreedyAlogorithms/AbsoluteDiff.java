import java.util.Arrays;

public class AbsoluteDiff {
    public static void main(String[] args) {
        int A[]={4,1,8,7};
        int B[]={2,3,6,5};
        
        Arrays.sort(A);
        Arrays.sort(B);
        int absoDiff=0;
        for(int i=0;i<A.length;i++){
            // int sum=A[i]-B[i];
            // if(sum<0){
            //     absoDiff=absoDiff+(-(sum));
            // }else{
            //     absoDiff+=sum;
            // }
            absoDiff+=Math.abs(A[i]-B[i]);
            
        }
        System.out.println(absoDiff);
    }
    
}
