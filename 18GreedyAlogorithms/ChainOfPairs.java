import java.util.Arrays;
import java.util.Comparator;

public class ChainOfPairs {
    public static void main(String[] args) {
        int pairs[][]={{5,24},{39,60},{5,28},{27,40},{50,90}};

        Arrays.sort(pairs,Comparator.comparingDouble(o ->o[1]));

        int chinLen=1;
        int chinEnd=pairs[0][1];
        for(int i=1;i<pairs.length;i++){
            if(chinEnd<=pairs[i][0]){
                chinLen++;
                chinEnd=pairs[i][1];
            }
        }
        System.out.println(chinLen);

         
    }
    
}
