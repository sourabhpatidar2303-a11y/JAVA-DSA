public class Factorial {
    public static int printFactorial(int n){
        // if(n==0){
        //     return 1;
        // }
        // int fac=printFactorial(n-1);
        // return n*fac;
        if(n==1){
            return 1;
        }
        int fac=n*printFactorial(n-1);
        return fac;
    }
    public static void main(String[] args) {
        int n=5;
        int ans=printFactorial(n);
        System.out.println(ans);
    }
    
}
