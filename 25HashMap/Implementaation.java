import java.util.*;

import javax.naming.LimitExceededException;
public class Implementaation {
    static  class HashMap<k,V> {
        private class  Node {
            K key;
            V value;
            public Node(k key,V value){
                this.key=key;
                this.value=value;
            }
        }

        private  int n;
        private int N;
        private LinkedList<Node> buckets[];

        @SuppressWarnings("unchecked")
        public HashMap(){
            this.N=4;
            this.buckets=new LinkedList[4];
            for(int i=0;i<4;i++){
                this.buckets[i]=new LinkedList<>();
            }
        }
        public int hashFunction(K key){

        }
        public void put(K key,V value){
            int bi=hashFunction(key);
        }
        
    }
    public static void main(String[] args) {
        
    }
}
