import java.util.*;

public class codeforces{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int countUppercase=0;
        int countLowercase=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)<=90){
                countUppercase++;
            }else{
                countLowercase++;
            }
        }
        if(countLowercase>=countUppercase){
            //String newString="";
            StringBuilder sb = new StringBuilder();
            for(int i=0;i<s.length();i++){
                if(s.charAt(i)<=90){
                    char ch=s.charAt(i);
                    ch=Character.toLowerCase(ch);
                    sb.append(ch);
                }else{
                    sb.append(s.charAt(i));
                }
            }
            System.out.println(sb);
        }else{
             //String newString="";
            StringBuilder sb = new StringBuilder();
            for(int i=0;i<s.length();i++){
                if(s.charAt(i)>=97){
                    char ch=s.charAt(i);
                    ch=Character.toUpperCase(ch);
                    sb.append(ch);
                }else{
                    sb.append(s.charAt(i));
                }
            }
            System.out.println(sb);
        }
    }
}