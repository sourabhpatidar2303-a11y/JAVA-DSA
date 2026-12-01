public class CircularQueuesUsingArrays {
    static class Queues{
        static int arr[];
        static int size;
        static int rear;
        static int front;

        Queues(int n){
            arr=new int[n];
            size=n;
            rear=-1;
            front=-1;
        }

        public static boolean isEmpty(){
            return rear==-1&&front==-1;
        }
        public static boolean isFull(){
            return (rear+1)%size==front;
        }
        //add
        public static void add(int data){
            if(isFull()){
                System.out.println("Queues is full");
                return;
            }
            if(front==-1){
                front=0;
            }
            rear=(rear+1)%size;
            arr[rear]=data;
        }
        //remove
        public static int remove(){
            if(isEmpty()){
                System.out.println("queues is empty");
                return -1;
            }
            int data=arr[front];
            if(front==rear){
                front=rear=-1;
            }else{
                front=(front+1)%size;
            }
            return data;
        }
        //peek
        public static int peek(){
            if(isEmpty()){
                System.out.println("queues is empty");
                return -1;
            }
            int data=arr[front];
            return data;
        }
    }
    public static void main(String[] args) {
        Queues q=new Queues(5);
        q.add(1);
        q.add(2);
        q.add(3);
        System.err.println(q.remove());
        q.add(4);
        System.err.println(q.remove());
        q.add(5);
        

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }

        
    }
}

