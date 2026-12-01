import java.util.*;
public class OperationsOnHM{
    public static void main(String[] args) {
        //create
        HashMap<String,Integer>hm=new HashMap<>();
        //Insert
        hm.put("India", 100);
        hm.put("china", 150);
        hm.put("us", 50);
        System.out.println(hm);

        //get
        // int population=hm.get("India");
        // System.out.println(population);

        // System.out.println(hm.get("Indonesia"));

        // //contains
        // System.out.println(hm.containsKey("India"));
        // System.out.println(hm.containsKey("Indonedia"));

        //remove
        System.out.println(hm.remove("India"));
        System.out.println(hm);

        //size()
        System.out.println(hm.size());

        //is empty
        System.out.println(hm.isEmpty());

        //clear function
        hm.clear();
        System.out.println(hm.isEmpty());
    }
}