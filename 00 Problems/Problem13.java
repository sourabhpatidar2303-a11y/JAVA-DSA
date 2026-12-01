import java.util.Scanner;

public class Problem13 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // base 
        if(n<=1) {
            System.out.println("not a prime number ");
        }
            boolean isprime = true;
        //checking for prime number
        for(int i = 2; i <=Math.sqrt(n); i++) {
            if((n % i)==0){
                // System.out.println("not a prime number");
                isprime = false;
                break;
                
            } //else {
            //     System.out.println("is a prime number");
            // }
        }

        if(isprime) {
            System.out.println("is a prime number");
        }
        else{
            System.out.println("is not a prime number");
        }      
    }    
}
