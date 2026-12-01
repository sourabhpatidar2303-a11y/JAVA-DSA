public class Pattern11 {
    public static void Hollowrhombus_pattren(int n) {
        for (int i = 1; i <= n; i++) {
            // space
            for (int j = 1; j <= (n - i); j++) {
                System.out.print(" ");
            }
            // star
            for (int j = 1; j <= n; j++) {
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            // //space
            // for(int j=1;j<=(i-1);j++){
            // System.out.print(" ");
            // }
            System.out.println();

        }
    }

    public static void main(String args[]) {
        Hollowrhombus_pattren(5);
    }

}
