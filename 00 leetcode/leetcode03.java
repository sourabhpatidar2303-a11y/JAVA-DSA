public class leetcode03{
    public static int FindMaxCount(int num[]){
        int count=0,max=0;
        for(int i=0;i<num.length;i++){
            if(num[i]==1){
                count+=1;
            }
            else{
                max=Math.max(max, count);
                count=0;
            }
        }
        max=Math.max(max, count);
        return max;

    }
    public static void main(String args[]){
        int num[]={1,1,0,1,1,1,0,1,1,1,1,1};
        int ans=FindMaxCount(num);
        System.out.println(ans);

    }
}