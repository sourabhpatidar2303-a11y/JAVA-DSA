public class TillingProblem{
    public static int tillingPro(int n){
        if(n==0 || n==1){
            return 1;
        }
        int fnm1=tillingPro(n-1);
        int fnm2=tillingPro(n-2);
        return fnm1+fnm2;
        // return totWays;
    }
    public static void main(String[] args) {
        int n=5;
        System.out.println(tillingPro(n));

    }
}