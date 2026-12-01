import java.util.Scanner;

public class Problem21 {
    public static boolean isPrime(int n){
        boolean isPrime=true;
        for(int a=3;a<=n;a++){
            for(int i=2;i<=a-1;i++){
                if(a%i==0){
                    isPrime=false;
                }
            }
        }
        return isPrime;
        
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        boolean reslut=isPrime(n);
        if(reslut=true){
            System.out.println(n);
        } else{
            System.out.println(n);
        }
    }
    
}
