public class KthAncestor{
    static class Node{
        int data;
        Node left,reight;

        public Node(int data){
            this.data=data;
            this.left=null;
            this.reight=null;
        }
    }
    public static int kAn(Node root,int n,int k){
        if(root==null){
            return -1;
        }

        if(root.data==n){
            return 0;
        }

        int leftDis=kAn(root.left, n, k);
        int reghtDis=kAn(root.reight, n, k);

        if(leftDis==-1&&reghtDis==-1){
            return -1;
        }

        int max=Math.max(leftDis, reghtDis);
        if(max+1==k){
            System.out.println(root.data+" ");
        }
        return max+1;
    }    
    public static void main(String[] args) {
        Node root=new Node(1);
        root.left=new Node(2);
        root.reight=new Node(3);
        root.left.left=new Node(4);
        root.left.reight=new Node(5);
        root.reight.left=new Node(6);
        root.reight.reight=new Node(7);
        
        int n1=5,k=1;
        kAn(root, n1, k);

    }
}