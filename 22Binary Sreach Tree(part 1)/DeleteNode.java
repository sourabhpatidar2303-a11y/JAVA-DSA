public class DeleteNode{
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
    // public static boolean sreach(Node root,int key){
    //     if(root==null){
    //         return false;
    //     }

    //     if(root.data==key){
    //         return true;
    //     }
    //     if(root.data>key){
    //         return sreach(root.left, key);
    //     }
    //     else{
    //         return sreach(root.reight, key);
    //     }
    // }
    public static Node delete(Node root,int val){
        if(root.data<val){
            root.reight=delete(root.reight, val);
        }else if(root.data>val){
            root.left=delete(root.left, val);
        }else{
            //case -1 leaf node
            if(root.left==null&&root.reight==null){
                return null;
            }
            //case-2 single node 
            if(root.left==null){
                return root.reight;
            }else if(root.reight==null){
                return root.left;
            }
            //case-3 both children 
            Node IS=findInorderSuccessor(root.reight);
            root.data=IS.data;
            root.reight=delete(root.reight, IS.data);

        }
        return root;
    }
    public static Node findInorderSuccessor(Node root){
        while (root.left!=null) {
            root=root.left;
        }
        return root;
    }
    public static void main(String[] args) {
         int values[]={5,1,3,4,2,7};
         int n=values.length;
         Node root=null;
         for(int i=0;i<values.length;i++){
            root=insert(root, values[i]);
         }
        // System.out.println(sreach(root, 1));
        inorder(root);
        System.out.println();

        root=delete(root, 5);
        inorder(root);
    }
}