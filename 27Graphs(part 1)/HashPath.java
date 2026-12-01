import java.util.*;

public class HashPath {
    static  class Edge{
        int src;
        int dest;
        int weight;
        public Edge(int s,int d,int w){
            this.src=s;
            this.dest=d;
            this.weight=w;
        }
    }
    static void creatingGraph(ArrayList<Edge>[] graph){
        for(int i=0;i<graph.length;i++){
            graph[i]=new ArrayList<>();
        }
        //0 vertex
        graph[0].add(new Edge(0, 1, 5));

        //1 vertex
        graph[1].add(new Edge(1, 0, 5));
        graph[1].add(new Edge(1, 2, 1));
        graph[1].add(new Edge(1, 3, 3));

        //2 vertex
        graph[2].add(new Edge(2, 1, 1));
        graph[2].add(new Edge(2, 3, 1));
        graph[2].add(new Edge(2,4, 2));

        //3 vertex
        graph[3].add(new Edge(3, 1, 3));
        graph[3].add(new Edge(3, 2, 1));

        //4 vertex
        graph[4].add(new Edge(4, 2, 2));
    }
    public static boolean hashPath(ArrayList<Edge>[] graph,int src,int dest,boolean visit[]){
        if(src==dest){
            return true;
        }
        visit[src]=true;
        for(int i=0;i<graph[src].size();i++){
            Edge e=graph[src].get(i);
            if(!visit[e.dest]&&hashPath(graph, e.dest, dest, visit)){
                return true;
            }
        }
        return false;
    }

    
    public static void main(String[] args) {
        int V=5;
        //int arr[]=new int[length];
        ArrayList<Edge>[] graph=new ArrayList[V];
        creatingGraph(graph);
        System.out.println(hashPath(graph, 0, 4, new boolean[V]));
    }
}
