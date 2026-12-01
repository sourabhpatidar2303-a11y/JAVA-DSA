import java.util.Scanner;

public class Problem15 {
    public static void  main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int factorial=1;
        for(int number=1;number<=n;number++){
            factorial=(n-number+1)*factorial;
        }
        System.out.println("The factorial is:"+factorial);
    }
    
}
