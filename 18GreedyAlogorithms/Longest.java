public class Longest {
    public static String longestStr(String str[],int i,String strAtThatLevel){
        int n=str.length;
        if(i==n-2){
            String newstr="";
            String strAtnextIndex=str[i+1];
            int j=0,k=0;
            while (j<strAtThatLevel.length()&&k<strAtnextIndex.length()) {
                char ch1=strAtThatLevel.charAt(j);
                char ch2=strAtnextIndex.charAt(k);
                if(ch1==ch2){
                    newstr+=ch1;
                }else{
                    break;
                }
                j++;
                k++;
            }
            return newstr;
        }

        String newStr=longestStr(str,i+1,str[i+1]);
        String ans="";
        int j=0,k=0;
        while (j<newStr.length()&&k<strAtThatLevel.length()) {
            char ch1=newStr.charAt(j);
            char ch2=strAtThatLevel.charAt(k);
            if(ch1==ch2){
                ans+=ch1;
            }else{
                break;
            }
            j++;
            k++;
        }
        return ans;



    }
    public static void main(String[] args) {
        String str[] = {"flower","flow","flight"};
        String ans=longestStr(str,0,str[0]);
        System.out.println(ans);
        
    }
    
}
