public class Problem36 {
    public static void stringComparesion(String letters){
        char ch=letters.charAt(0);
        //System.out.println(ch);
        int count=0;
        for(int i=0;i<letters.length();i++){
            if(letters.charAt(i)==ch){
                count++;
            } else{
                System.out.print(ch);
                System.out.print(count);
                ch=letters.charAt(i);
                count=1;
            }
        }
        System.out.print(ch);
        System.out.print(count);

    }
    public static void main(String[] args) {
        String letters="aaabbcccdd";
        stringComparesion(letters);
        
    }
    
}
