import java.util.PriorityQueue;

public class ConnectingCities{

    static  class Edge implements Comparable<Edge>{
        int src;
        int cost;
        public Edge(int s,int c){
            this.src=s;
            this.cost=c;
        }
        @Override 
        public int compareTo(Edge e2){
            return this.cost-e2.cost;
        }
    }

    public static int connectingCities(int cities[][]){
        PriorityQueue<Edge>pq=new PriorityQueue<>();
        boolean vis[]=new boolean[cities.length];
        int finalCost=0;
        pq.add(new Edge(0, 0));

        while (!pq.isEmpty()) {
            Edge curr=pq.remove();
            if(!vis[curr.src]){
                vis[curr.src]=true;
                finalCost+=curr.cost;

                for(int i=0;i<cities[curr.src].length;i++){
                    if(cities[curr.src][i]!=0){
                        pq.add(new Edge(i, cities[curr.src][i]));
                    }
                    

                }
            }
        }
        return finalCost;

    }
    public static void main(String args[]) {

        int cities[][] = {
            {0, 1, 2, 3, 4},
            {1, 0, 5, 0, 7},
            {2, 5, 0, 6, 0},
            {3, 0, 6, 0, 0},
            {4, 7, 0, 0, 0}
        };
        System.out.println(connectingCities(cities));

    }

}