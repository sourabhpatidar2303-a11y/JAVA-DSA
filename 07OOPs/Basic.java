public class Basic {
    public static void main(String[] args) {
        
        String s="221";
        for(int i=s.length()-1;i>=1;i--){
            if(s.charAt(i)>=s.charAt(i-1)){
                System.out.print(s.charAt(i));
            }
        }
        System.err.print(s.charAt(0));
    }
    
}
