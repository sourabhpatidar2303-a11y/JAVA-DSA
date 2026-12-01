public class PrintXPowerN {
    public static int findXToThePowerN(int x,int n){
        if(n==0){
            return 1;
        }
        int fnm1=findXToThePowerN(x, n-1);
        int fn=2*fnm1;
        return fn;

    }
    public static int optimizedPower(int x,int n){
        System.out.print(n+" ");
        if(n==0){
            return 1;
        }
        int halfPower=optimizedPower(x, n/2);
        int halfPowerSq=halfPower*halfPower;

        // n is odd;
        if((n%2)!=0){
            halfPowerSq=2*halfPowerSq;
        }

        return halfPowerSq;
    }
    public static void main(String[] args) {
        int x=2;
        int n=4;
        //System.out.println(findXToThePowerN(x, n));
        System.out.println(optimizedPower(x, n));
    }
    
}
