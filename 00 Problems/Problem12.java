import java.util.Scanner;

public class Problem12 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        while (true) {
            System.out.print("enter your number:");
            int i=sc.nextInt();
            if (i%10==0) {
                // System.out.println("hw");
                break;
            }
            System.out.println(i);
          
        }

    }
}
