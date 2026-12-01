import java.util.Scanner;

public class Problem18 {
    public static int factorialcal(int num1){
        int fact=1;
        for(int i=0;i<num1;i++){
            fact=fact*(num1-i);
        }
        return fact;

    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        // int ans=factorialcal(n);
        // System.out.println(ans);
        // ans=factorialcal(4);
        // System.out.println(ans);
        System.out.println(factorialcal(n));
        System.out.println(factorialcal(5));



    }
    
    
}
