public class Problem37 {
    public static void oddAbdEven(int n){
        int rem=n%2;
        if(rem==0){
            System.out.println("even");
        } else{
            System.out.println("odd");
        }

    }
    public static void clearBit(int n,int i){
        int bitMask=(1<<i);
        System.out.println(n ^ bitMask);

    }
    public static void main(String args[]){
        oddAbdEven(6);
        oddAbdEven(9);
        oddAbdEven(13);

        clearBit(10, 1);

    }
    
    

    
}
