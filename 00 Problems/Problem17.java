public class Problem17 {
    public static int multiplay(int num1,int num2){
        int product = num1 * num2;
        return product;

    }
    public static void main(String args[]){
        int a=3;
        int b=5;
        int prod=multiplay(3,5);
        System.out.println(prod);
        prod=multiplay(5, 10);
        System.out.println(prod);

    }
    
}
