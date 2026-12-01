public class Pattern10 {
    public static void Rhombus_pattren(int n){
        for(int i=1;i<=n;i++){
            //space
            for(int j=1;j<=(n-i);j++){
                System.out.print(" ");
            }
            //star
            for(int j=1;j<=n;j++){
                System.out.print("*");
            }
            //space
            for(int j=1;j<=(i-1);j++){
                System.out.print(" ");
            }
            System.out.println();

        }
    }
    public static void main(String args[]){
        Rhombus_pattren(5);
    }
    
}
