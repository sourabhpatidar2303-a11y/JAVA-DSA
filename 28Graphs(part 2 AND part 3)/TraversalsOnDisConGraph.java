import java.util.*;
public class TraversalsOnDisConGraph{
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




    public static void bfs(ArrayList<Edge>[] graph){
        boolean visit[]=new boolean[graph.length];
        for(int i=0;i<graph.length;i++){
            if(!visit[i]){
                bfsUtil(graph,visit);
            }
        }


    }
    public static void bfsUtil(ArrayList<Edge>[] graph,boolean visit[]){
        Queue<Integer> q=new LinkedList<>();
        
        q.add(0);

        while (!q.isEmpty()) {
            int curr=q.remove();

            if(!visit[curr]){
                System.out.print(curr+" ");
                visit[curr]=true;
                for(int i=0;i<graph[curr].size();i++){
                    Edge e=graph[curr].get(i);
                    q.add(e.dest);
                }
            }
        }

    }



    public static void dfs(ArrayList<Edge>[] graph){
        boolean visit[]=new boolean[graph.length];
        for(int i=0;i<graph.length;i++){
            if(!visit[i]){
                dfsUtil(graph, i, visit);
            }
        }
    }
    public static void dfsUtil(ArrayList<Edge>[] graph,int curr,boolean visit[]){
        System.out.print(curr+" ");
        visit[curr]=true;

        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            if(!visit[e.dest]){
                dfsUtil(graph, e.dest,visit);
            }
        } 
    }

    

    
    public static void main(String[] args) {
        int V=5;
        //int arr[]=new int[length];
        ArrayList<Edge>[] graph=new ArrayList[V];
        creatingGraph(graph);
        // for(int i=0;i<graph[2].size();i++){
        //     Edge e=graph[2].get(i);
        //     System.out.println(e.dest);
        // }
        bfs(graph);




        
    }
}