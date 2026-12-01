import java.util.*;

public class Iteration {
    public static void main(String[] args) {
        HashMap<String,Integer>hm=new HashMap<>();
        //Insert
        hm.put("India", 100);
        hm.put("china", 150);
        hm.put("us", 50);
        hm.put("Nepal", 5);
        hm.put("indonesia", 6);

        //Iterate
        Set<String>keys=hm.keySet();
        System.out.println(keys);

        for (String k : keys) {
            System.out.println("key="+k+" i, value="+hm.get(k));
            
        }

    }
}
