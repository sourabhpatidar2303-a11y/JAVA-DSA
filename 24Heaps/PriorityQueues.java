import java.util.Comparator;
import java.util.PriorityQueue;
public class PriorityQueues{
    static class Student implements Comparable<Student> {

        String name ;
        int rank;
        Student(String name,int rank){
            this.name=name;
            this.rank=rank;
        }

        @Override 
        public int compareTo(Student s2){
            return this.rank-s2.rank;
        }
        
    }
    public static void main(String args[]){
        //asending order
        //PriorityQueue<Integer>pq=new PriorityQueue<>();
        //desendingOrder
        PriorityQueue<Student>pq=new PriorityQueue<>();
        pq.add(new Student("A", 2));
        pq.add(new Student("B", 14));
        pq.add(new Student("C", 1));
        pq.add(new Student("D", 9));
        while (!pq.isEmpty()) {
            System.out.println(pq.peek().name+"->"+pq.peek().rank);
            pq.remove();
        }
    }
}