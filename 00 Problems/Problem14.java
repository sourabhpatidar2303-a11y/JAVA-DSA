import java.util.Scanner;

public class Problem14 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int evensum=0;
        int oddsum=0;
        for(int interger=1;interger<=n;interger++){
            if (interger%2==0) {
                evensum=evensum+interger;               
            } else{
                oddsum=oddsum+interger;
            }
        }
        System.out.println("The evensum is :"+evensum);
        System.out.println("The oddsum is :"+oddsum);

    }
    
}
