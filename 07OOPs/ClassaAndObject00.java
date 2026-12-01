// import java.util.*;
public class ClassaAndObject00 {
    public static void main(String args[]){
        Pen p1= new Pen();
        p1.setColor("Blue");
        System.out.println(p1.color);
        p1.setTip(5);
        System.out.println(p1.tip);
        
    }
} 
    class Pen{
        //properties or attributes:
        String color;
        int tip;
        //functions or data:
        void setColor(String newColor){
            color=newColor;
        }
        void setTip(int newTip){
            tip=newTip;
        }
    }
    
