public class Print1ToN {
    public static void printIec(int n){
        // if(last==n+1){
        //     System.err.print(last);
        //     return;
        // }
        // System.out.print(n+" ");
        // printIec(n+1, last);
        if(n==1){
            System.out.print(n+" ");
            return;
        }
        printIec(n-1);
        System.out.print(n+" ");

    }
    public static void main(String[] args) {
        int n=10;
        // int last=10;
        printIec(n);

    }
    
}
