import java.util.*;
public class CountDistinctEle {
    public static void main(String[] args) {
        int distinctEle[]={4,3,2,5,6,7,3,4,2,1};
        HashSet<Integer>set=new HashSet<>();
        for(int i=0;i<distinctEle.length;i++){
            set.add(distinctEle[i]);
        }
        System.out.println(set.size());

    }
}