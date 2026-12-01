public class Pattern06 {
    public static void Inverted_pyramid_with_no(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print(j);
            }
            // for(int j=1;j<=i-1;j++){
            //     System.out.print(" ");
            // }
            System.out.println();
        }
    }
    public static void main(String args[]){
        Inverted_pyramid_with_no(5);
    }
    
}
