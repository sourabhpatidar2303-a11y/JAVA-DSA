import java.util.LinkedHashMap;
import java.util.TreeMap;

public class Treemap {
    public static void main(String[] args) {
        // LinkedHashMap<String,Integer>lhm=new LinkedHashMap<>();
        // lhm.put("India",100);
        // lhm.put("china",150);
        // lhm.put("Indonesia",6);
        // System.out.println(lhm);
        TreeMap<String,Integer>tm=new TreeMap<>();
        tm.put("India",100);
        tm.put("China",150);
        tm.put("Indonesia",6);
        //tm.put("america", 10);
        System.out.println(tm);
    }
}
