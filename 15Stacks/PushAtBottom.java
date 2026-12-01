import java.util.Stack;

public class PushAtBottom{
    public static void pushaAtBottom(Stack<Integer>s,int data) {
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        int top=s.pop();
        pushaAtBottom(s,data);
        s.push(top);
    }
    public static void print(Stack<Integer>s){
        while (!s.isEmpty()) {
            System.out.println(s.pop());
            
        }

    }
    public static void main(String[] args) {
        Stack<Integer> s=new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);

        int data=4;
        pushaAtBottom(s,data);
        print(s);
    }
    
}