import java.util.Scanner;

public class Problem03 {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        if(a>=b && a>=c){
            System.out.println(a + "is a lagest number");
        } else if(b>=c){
            System.out.println(b + "is a lagest number");
        } else{
            System.out.println(c + "is a lagest number");
        }
    }
    
    
     
    
}
