import java.util.*;

public class BasicString00 {
    public static void charAtMethod(String name){
        for(int i=0;i<name.length();i++){
            System.out.print(name.charAt(i)+" ");
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        // creation of string 
        String str00[]={"sourabh","patidar","raja","gupta"};//arrays ki form me stor kiya he
        String str="Sourabh";
        String str1=new String("patidar");

        //input output
        String str2=sc.nextLine();
        System.out.println(str2);

        //String length
        String str3="sourabh patidar";
        System.out.println(str3.length());

        //string charAt method
        System.out.println(str3.charAt(0));
        
        //Ex of this properties
        String name="java programing";
        charAtMethod(name);

    }
    
}
