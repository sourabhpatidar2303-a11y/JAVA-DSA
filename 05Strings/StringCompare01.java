public class StringCompare01 {
    public static void main(String[] args) {
        String s1="equal";
        String s2="equal";
        String s3=new String("equal");

        //compare
        if(s1==s2){
            System.out.println("equal");
        } else{
            System.out.println("not equal");
        }

        // if(s1==s3){
        //     System.out.println("equal");
        // } else{
        //     System.out.println("not equal");

        //who to fix this problem by including (.equals syntex)
        if(s1.equals(s3)){
            System.out.println("equal");
        } else{
            System.out.println("not equal");
        }
        
    }
    
}
