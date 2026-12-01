public class Problem35 {
    public static void main(String[] args) {
        String intro="hi i am sourabh";
        //convert letters to uppercase
        char ch=' ';
        //char upperCase=Character.toUpperCase('h');
        System.out.print(Character.toUpperCase(intro.charAt(0)));
        for(int i=1;i<intro.length();i++){
            if(intro.charAt(i)==ch && i+1<intro.length()){
                System.out.print(" "+Character.toUpperCase(intro.charAt(i+1)));
                i++;
            } else{
                System.out.print(intro.charAt(i));
            }
        }
    }
    
}
