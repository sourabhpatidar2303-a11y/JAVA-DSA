import java.util.*;

public class StringBuilderDemo{
    public static void main(String[] args) {
        //syntex of Strng builder
        StringBuilder sb = new StringBuilder("HI");
        for(char ch='a';ch<='z';ch++){
            sb.append(ch);
            //append means ek ke piche ek
        }
        System.out.println(sb);
    }
}