public class ClearLastIBits {
    public static void main(String[] args) {
        int i=2;
        int nums=15;
        int result=nums&((-1)<<i);
        System.out.println(result);
    }
    
}
