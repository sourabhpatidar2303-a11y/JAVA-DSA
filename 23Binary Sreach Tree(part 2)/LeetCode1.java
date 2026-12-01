import java.util.*;

public class LeetCode1 {
    public static void main(String[] args) {
        int timeSeries[] ={1,4}; 
        int time=2;
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<timeSeries.length;i++){
            int duration=2;
            int currSec=timeSeries[i];
            while(duration>0){
                list.add(currSec);
                currSec++;
                duration--;
            }
        }
        System.out.println(list);
    
        int count[]=new int[timeSeries.length*time];
        for(int i=0;i<list.size();i++){
            count[list.get(i)]++;
        }
        int ans=0;
        for(int i=0;i<count.length;i++){
            if(count[i]!=0){
                ans++;
            }
        }
        System.out.println(ans);
    }
}
