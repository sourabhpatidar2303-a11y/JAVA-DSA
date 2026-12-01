public class pattern12 {
    public static void Diamond_pattern(int n){
        for(int i=1;i<=n;i++){
            //space
            for(int j=1;j<=(n-i);j++){
                System.out.print(" ");
            }
            //star
            for(int j=1;j<=2*(i-1)+1;j++){
                System.out.print("*");
            }    
            System.out.println();     
        }
        n-=1;
        for(int i=n;i>=1;i--){
            //space
            for(int j=1;j<=((n+1)-i);j++){
                System.out.print(" ");
            }
            //star
            for(int j=1;j<=2*(i-1)+1;j++){
                System.out.print("*");
            }    
            System.out.println();     
        }
    }
    public static void main(String args[]){
        Diamond_pattern(4);
    }
    
}
