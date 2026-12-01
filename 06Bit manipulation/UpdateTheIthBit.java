import java.util.Scanner;

public class UpdateTheIthBit {
    public static void setIthBit(int nums,int i){
        int result=nums|(1<<i);
        System.out.println(result);
    }

    public static void clearIthBit(int nums,int i){
        int result=nums^(1<<i);
        System.out.println(result);
    }

    public static void main(String[] args) {
        int i=1;
        int nums=10;

        Scanner sc=new Scanner(System.in);
        int newBit=sc.nextInt();
        if(newBit==1){
            clearIthBit(nums,i);
        } else{
            setIthBit(nums,i);
        }
       
    }
    
}
