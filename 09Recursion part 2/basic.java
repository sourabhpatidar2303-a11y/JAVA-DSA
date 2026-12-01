public class basic {
    public static int nToTwo(int n ,int power){
        if(power==0){
            return 1;
        }
        int powm1=nToTwo(2, power-1);
        int fn=n*powm1;
        return fn;

    }
    public static void main(String[] args){
        System.out.println(nToTwo(2, 10));
    }
    
}
