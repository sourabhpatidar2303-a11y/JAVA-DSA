public class Problem10 {
    public static void main(String args[]){
        int  n=10899;
        int reverse;
        while (n>0) {
            reverse= n%10;
            System.out.print(reverse);
            n=n/10;
        }
        System.out.println();
    }
    
}
