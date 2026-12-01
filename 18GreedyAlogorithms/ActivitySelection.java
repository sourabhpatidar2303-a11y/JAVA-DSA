import java.util.*;
public class ActivitySelection{
    public static void main(String args[]){
        int start[]={1,3,0,5,8};
        int end[]={9,6,4,7,9};

        // if end array is not sort than we use this method
        int activites[][]=new int[start.length][3];
        for(int i=0;i<start.length;i++){
            activites[i][0]=i;
            activites[i][1]=start[i];
            activites[i][2]=end[i];
        }
        //lembda function -> is shortform
        Arrays.sort(activites,Comparator.comparingDouble(o -> o[2]));

        int maxAct=0;
        ArrayList<Integer>ans=new ArrayList<>();

        maxAct=1;
        // int lastEnd=end[0];
        int lastEnd=activites[0][2];
        // ans.add(0);...........
        ans.add(activites[0][0]);

        for(int i=1;i<end.length;i++){
            if(activites[i][1]>=lastEnd){
                maxAct++;
                ans.add(activites[i][0]);
                lastEnd=activites[i][2];
            }
        }
        System.out.println("max activity :"+maxAct);
        for(int i=0;i<ans.size();i++){
            System.out.print("A"+ans.get(i)+" ");
        }
        System.out.println();
    }
}