public class PrintInRange{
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
    public static void inorder(Node root){
        if(root==null){
            return ;
        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.reight);
    }
    public static void print(Node root,int k1,int k2){
        if(root==null){
            return;
        }
        if(root.data>=k1&&root.data<=k2){
            print(root.left, k1, k2);
            System.out.print(root.data+" ");
            print(root.reight, k1, k2);
        }
        else if(root.data<k1){
            print(root.left, k1, k2);
        } else{
            print(root.reight, k1, k2);
        }
    }
    public static void main(String[] args) {
         int values[]={8,5,10,11,14,3,2,1,6};
         Node root=null;
         for(int i=0;i<values.length;i++){
            root=insert(root, values[i]);
         }
         inorder(root);
         System.out.println();
         print(root, 5, 12);
    }
}