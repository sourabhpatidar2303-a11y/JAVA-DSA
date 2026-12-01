import java.util.HashSet;
import java.util.Iterator;

public class Hashset {
    public static void main(String[] args) {
        HashSet<Integer>set=new HashSet<>();
        //add
        set.add(1);
        set.add(5);
        set.add(2);
        set.add(1);
        set.add(5);
        System.out.println(set);

        //contains
        if(set.contains(2)){
            System.out.println("contains");
        }else{
            System.out.println("not contains");
        }

        // //remove
        // set.remove(2);
        // System.out.println(set);

        // //size
        // System.out.println(set.size());

        // //clear
        // set.clear();

        // //isempty
        // set.isEmpty();

        //Iteration 
        // Iterator it=set.iterator();
        // while(it.hasNext()){
        //     System.out.println(it.next());
        // }
        
        //advanded loop
        for (Integer integer : set) {
            System.out.println(integer);
        }

        
        
    }
}
