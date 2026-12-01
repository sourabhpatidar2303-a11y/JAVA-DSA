import java.util.Scanner;

public class Problem04 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int number= sc.nextInt();
        // if (number>=33){
        //     System.out.println(" you are PASS");
        // } else if(number<33){
        //     System.out.println(" you are FALL");
        // }

        String reportCard=(number>=33)?"you are PASS":"you are FALL";
        System.out.println(reportCard);
    }
}
