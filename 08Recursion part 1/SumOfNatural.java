public class SumOfNatural{
    public static int calcSum(int n){
        if(n==1){
            return 1;
        }
        int prevSum=calcSum(n-1);
        int sum=n+prevSum;
        return sum;
    }
    public static void main(String[] args) {
        int n=3;
        int ans=calcSum(n);
        System.out.println(ans);

    }
}