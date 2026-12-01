public class Problem32 {
    public static void shortestPath(String shPath){
        char west='W',east='E',south='S',north='N';
        int x=0,y=0;
        for(int i=0;i<shPath.length();i++){
            if(shPath.charAt(i)==west){
                x+=-1;
            }
            if(shPath.charAt(i)==north){
                y+=1;
            }
            if(shPath.charAt(i)==east){
                x+=1;
            }
            if(shPath.charAt(i)==south){
                y+=-1;
            }
        }
        int result=(x*x)+(y*y);
        System.out.println(Math.sqrt(result));

    }
    public static void main(String args[]){
        String shPath="WNEENESENNN";
        shortestPath(shPath);


    }
    
}
