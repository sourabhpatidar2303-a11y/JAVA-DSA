public class Problem33 {
    public static String subString(String str,int s1,int se){
        String subString="";
        for(int i=s1;i<se;i++){
            // System.out.print(str.charAt(i));
            subString+=str.charAt(i);
        }
        return subString;
    }
    public static void main(String args[]){
        String str="HelloWorld";
        System.out.println(subString(str, 0, 5));

    }
    
}
