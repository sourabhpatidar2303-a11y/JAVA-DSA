public class Problem20 {
    public static boolean isPrime(int n){
        // boolean isPrime=true;
        // for(int i=2;i<=(n-1);i++){
        //     if(n%i==0){
        //         isPrime=false;
        //         break;
        //     }
        // }
        // return isPrime;

        if (n==2){
            return true;
        }
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
        }
        return false;
    }
    public static void main(String args[]){
        System.out.println(isPrime(5));

    }
    
}
