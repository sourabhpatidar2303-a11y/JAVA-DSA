public class Pattern08 {
    public static void Zero_one_triangle(int n){
        // int k=1;
        // for(int i=0;i<n;i++){
        //     for(int j=i;j<k;j++){
        //         if(j%2==0){
        //             System.out.print("0");
        //         } else{
        //             System.out.print("1");
        //         }
        //     }
        //     k+=2;
        //     System.out.println();
               
        // }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                if((i+j)%2==0){
                    System.out.print("1");
                } else{
                    System.out.print("0");
                }
            }
            System.out.println();

        }
    }
    public static void main(String args[]){
        Zero_one_triangle(5);
    }
    
}
