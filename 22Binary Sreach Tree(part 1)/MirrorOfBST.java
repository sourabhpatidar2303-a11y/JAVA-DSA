public class MirrorOfBST{
    static class Node{
        int data;
        Node left;
        Node reight;

        Node(int data){
            this.data=data;
            this.left=null;
            this.reight=null;
        }
    }
    public static Node insert(Node root,int val){
        if(root==null){
            root=new Node(val);
            return root;
        }

        if(root.data>val){
            root.left=insert(root.left, val);
        }else{
            root.reight=insert(root.reight, val);
        }
        return root;
    }
    public static void preorder(Node root){
        if(root==null){
            return ;
        }
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.reight);
    }
    public static Node mirror(Node root){
        if(root==null){
            return null;
        }
        Node leftSub=mirror(root.left);
        Node rightSub=mirror(root.reight);

        root.left=rightSub;
        root.reight=leftSub;

        return root;
    }
    public static void main(String[] args) {
        int values[]={8,5,3,6,10,11};
        Node root=null;
        for(int i=0;i<values.length;i++){
           root=insert(root, values[i]);
        }
        
        root=mirror(root);
        preorder(root);
    }
}