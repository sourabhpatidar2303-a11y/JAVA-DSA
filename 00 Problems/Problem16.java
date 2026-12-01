public class Problem16 {
    public static int productOfAAndB(int a,int b){
        int product=a*b;
        return product;
    }
    public static void main(String args[]){
        int a=5;
        int b=10;
        int prod=productOfAAndB(a,b);
        System.out.println("a*b is:"+prod);
        int newProd=productOfAAndB(15, 10);
        System.out.println("a*b is:"+newProd);


    }
    
}
