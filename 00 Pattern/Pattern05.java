public class Pattern05 {
    // public static void invertedPyramid(int totRow, int totCol){
    //     for(int i=1;i<=totRow;i++){
    //         for(int j=1;j<=totCol;j++){
    //             if(i==totRow || j==totCol || (i==2 && j==3) || (i==3 && j==2) || (i==3 && j==3)){
    //                 System.out.print("*");
    //             } else{
    //                 System.out.print(" ");
    //             }
    //         }
    //         System.out.println();
    //     }

    // }
    public static void invertedPyramid(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
             for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
            
        }
    }
     public static void main(String args[]){
        // invertedPyramid(4, 4);
        invertedPyramid(4);
     }

    
}
