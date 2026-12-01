import java.util.ArrayList;

public class MinDistance {
    static class Node{
        int data;
        Node left,reight;

        public Node(int data){
            this.data=data;
            this.left=null;
            this.reight=null;
        }
    }
    
    public static Node lca2(Node root,int n1,int n2){
        if(root==null||root.data==n1||root.data==n2){
            return root;
        }

        Node leftLca=lca2(root.left, n1, n2);
        Node reughtLca=lca2(root.reight, n1, n2);

        if(leftLca==null){
            return reughtLca;
        }
        if(reughtLca==null){
            return leftLca;
        }
        return root;
    }
    public static int lcaDist(Node root,int n){
        if(root==null){
            return -1;
        }
        if(root.data==n){
            return 0;
        }
        int leftDist=lcaDist(root.left, n);
        int reightDist=lcaDist(root.reight, n);

        if(leftDist==-1&&reightDist==-1){
            return -1;
        }else if(leftDist==-1){
            return reightDist+1;
        }else{
            return leftDist+1;
        }

    }
    public static int minDis(Node root,int n1,int n2){
        Node lca=lca2(root, n1, n2);
        int dist1=lcaDist(lca,n1);
        int dist2=lcaDist(lca ,n2);

        return dist1+dist2;
    }
    public static void main(String[] args) {
        Node root=new Node(1);
        root.left=new Node(2);
        root.reight=new Node(3);
        root.left.left=new Node(4);
        root.left.reight=new Node(5);
        root.reight.left=new Node(6);
        root.reight.reight=new Node(7);
        
        int n1=4,n2=5;
        System.out.println(minDis(root, n1, n2));

    }
}
