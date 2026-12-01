public class BasicClassObject00 {
    public static void main(String[] args) {
        //created a pen object called p1
        Pen p1=new Pen();
        p1.setNewcolour("blue");
        System.out.println(p1.colour);
        p1.setNewTip(5);
        System.out.println(p1.tip);

        p1.colour="yellow";
        System.out.println(p1.colour);    
    }
    
}
class Pen{
    String colour;
    int tip;

    void setNewcolour(String newColor){
        colour=newColor;
    }
    void setNewTip(int newTip){
        tip=newTip;
    }

}
