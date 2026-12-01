public class FindIthBit01 {
    public static void main(String[] args) {
        int i=2;
        int nums=15;
        //i means Find Ith Bit:
        int result=nums&(1<<i);
        if(result!=0){
            System.out.println(1);
        } else{
            System.err.println(0);
         }
    }  
}
