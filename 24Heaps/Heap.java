import java.util.*;
public class Heap {
    static class Heaps{
        ArrayList<Integer>a=new ArrayList<>();

        public void print(){
            for(int i=0;i<a.size();i++){
                System.out.print(a.get(i)+",");
            }
            System.out.println();
        }

        public void add(int data){
            //addd data in last index
            a.add(data);

            //fix the position of element
            int x=a.size()-1;//idx of insert element
            int par=(x-1)/2;//idx of insert element parent
            while (a.get(x)<a.get(par)){
                //swap
                int temp=a.get(x);
                a.set(x, a.get(par));
                a.set(par, temp);

                x=par;
                par=(x-1)/2;
            }
        }
        public int peek(){
            return a.get(0);
        }

        private void heapify(int i){
            int left=2*i+1;
            int right=2*1+2;
            int minIdx=i;

            if(left<a.size()&&a.get(minIdx)>a.get(left)){
                minIdx=left;
            }
            if(right<a.size()&&a.get(minIdx)>a.get(right)){
                minIdx=right;
            }
            if(minIdx!=i){
                //swap
                int temp=a.get(i);
                a.set(i, a.get(minIdx));
                a.set(minIdx, temp);

                heapify(minIdx);
            }


        }
        public int remove(){
            int data=a.get(0);

            //1st step
            int temp=a.get(0);
            a.set(0, a.get(a.size()-1));
            a.set(a.size()-1, temp);
            //remove 
            a.remove(a.size()-1);
            //3rd step
            heapify(0);
            return data;
        }

        public boolean isEmpty(){
            return a.size()==0;
        }

    }
    public static void main(String args[]){
        Heaps h=new Heaps();
        h.add(3);
        h.add(2);
        h.add(5);

       while (!h.isEmpty()) {
        System.out.println(h.peek());
        h.remove();
       }

        
    }
    
}
