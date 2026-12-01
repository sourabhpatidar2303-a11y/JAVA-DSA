public class DectoBi09 {
    public static void decToBi(int n){
        int pow=0;
        int binNo=0;
        while (n>0) {
            int rem=n%2;
            binNo=binNo+(rem*(int)Math.pow(10,pow));

            pow++;
            n=n/2;

            // System.out.print(largest);
            // n=n/2;
            // if(n==1){
            //     System.out.print("1");
            //     break;
            // } 
        }
        System.out.println(binNo);

    }
    public static void main(String args[]){
        decToBi(8);
    }
    
}
