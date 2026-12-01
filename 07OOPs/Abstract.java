public class Abstract {
    public static void main(String args[]){
        chiken c=new chiken();
        c.eat();
        
        System.out.println(c.color);
        

    }
    
}
abstract class Animal{
    String color;
    Animal(){
        System.out.println("conts is called:");
        
    }
    void eat(){
        System.out.println("animal eats");
        color="brown";
    }
    abstract void walks();
}

class Horse extends Animal{
    Horse(){
        System.out.println("conts is called house");
    }
    void walks(){
        System.out.println("walks in 4 lags:");
        color="black";

    }
}

class chiken extends Horse{
    chiken(){
        System.out.println("conts is called chiken");
        
    }
    void walks(){
        System.out.println("walks in 5 lags:");
        color="yellow";
    }
    
}