import java.util.*;


public class Bipartite {
    static  class Edge{
        int src;
        int dest;
        int weight;
        public Edge(int s,int d){
            this.src=s;
            this.dest=d;
            
        }
    }
       static void createGraph(ArrayList<Edge> graph[]) {

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 3));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 4));

        graph[3].add(new Edge(3, 1));
        graph[3].add(new Edge(3, 4));

        graph[4].add(new Edge(4, 2));
        graph[4].add(new Edge(4, 3));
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

    public static  boolean isBipartite(ArrayList<Edge>[] graph){
        int col[]=new int [graph.length];
        for(int i=0;i<col.length;i++){
            col[i]=-1;//no col
        }

        Queue<Integer>q=new LinkedList<>();

        for(int i=0;i<col.length;i++){
            if(col[i]==-1){
                q.add(i);
                col[i]=0;//yellow
                while (!q.isEmpty()) {
                    int curr=q.remove();
                    for(int j=0;j<graph[curr].size();j++){
                        Edge e=graph[curr].get(j);
                        if(col[e.dest]==-1){
                            int nextCol=col[curr]==0 ? 1:0;
                            col[e.dest]=nextCol;
                            q.add(e.dest);
                        } else if(col[e.dest]==col[curr]){
                            return false;
                        }
                    }
                }

            }
        }
        return  true;

    }

    public static void main(String[] args) {
        int V=5;
        //int arr[]=new int[length];
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph=new ArrayList[V];
        createGraph(graph);
        System.out.println(isBipartite(graph));
    }
}
