import java.util.*;
public class FractionalKnapsack {
    public static void main(String[] args) {
        int weight[]={30,10,20};
        int value[]={120,60,100};
        int capacity=50;
        double ratio[][]=new double[value.length][2];

        // Integer ratio[]=new Integer[weight.length];
        for(int i=0;i<value.length;i++){
            ratio[i][0]=i;
            ratio[i][1]=value[i]/(double)weight[i];
        }

        Arrays.sort(ratio,Comparator.comparingDouble(o -> o[1]));

        // Arrays.sort(ratio, Collections.reverseOrder());
        // for(int i=ratio.length-1;i>=0;i--){
        //     System.out.println(ratio[i]);
        // }
        int maxValue=0;
        for(int i=ratio.length-1;i>=0;i--){
            int idx=(int)ratio[i][0];
            if(capacity>=weight[idx]){
                maxValue=maxValue+value[idx];
                capacity=capacity-weight[idx];
            }else{
                maxValue=maxValue+((int)ratio[i][1]*capacity);
            }
        }
        System.out.println(maxValue);
    }
}
