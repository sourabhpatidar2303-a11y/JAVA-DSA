public class TransFormSum {
    static class Node{
        int data;
        Node left,reight;

        public Node(int data){
            this.data=data;
            this.left=null;
            this.reight=null;
        }
    }
    public static int tranform(Node root){
        if(root==null){
            return 0;
        }
        int leftChild=tranform(root.left);
        int reightChild=tranform(root.reight);

        int data=root.data;
        
        int newLeft=root.left==null ? 0 :root.left.data;
        int newReight=root.reight==null? 0 :root.reight.data;

        root.data=newLeft+leftChild+newReight+reightChild;

        return data;
    }
    public static void preordre(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.data+" ");
        preordre(root.left);
        preordre(root.reight);
    }
    public static boolean sreach(Node root ,int k){
        if(root==null){
            return false;
        }
        if(root.data==k){
            
            return true;
        }
        return sreach(root.left, k)||sreach(root.reight, k);
        
    }
    public static void main(String[] args) {
        Node root=new Node(1);
        root.left=new Node(2);
        root.reight=new Node(3);
        root.left.left=new Node(4);
        root.left.reight=new Node(5);
        root.reight.left=new Node(6);
        root.reight.reight=new Node(7);
        
        // tranform(root);
        // preordre(root);
        System.out.println(sreach(root, 4));
    }
}
