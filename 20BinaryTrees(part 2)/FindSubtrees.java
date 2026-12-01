public class FindSubtrees {
    static class Node{
        int data;
        Node left,reight;

        public Node(int data){
            this.data=data;
            this.left=null;
            this.reight=null;
        }
    }
    public static boolean isIdentical(Node node,Node subRoot){
        if(node==null&&subRoot==null){
            return true;
        }else if (node==null||subRoot==null||node.data!=subRoot.data) {
            return false;
        }

        if(!isIdentical(node.left, subRoot.left)){
            return false;
        }
        if(!isIdentical(node.reight, subRoot.reight)){
            return false;
        }

        return true;
    }
    public static boolean isSubtrees(Node root,Node subRoot){
        if(root==null){
            return false;
        }

        if(root.data==subRoot.data){
            if(isIdentical(root,subRoot)){
                return true;
            }
        }

        return isSubtrees(root.left, subRoot) || isSubtrees(root.reight, subRoot);
    }
    public static void main(String[] args) {
        Node root=new Node(1);
        root.left=new Node(2);
        root.reight=new Node(3);
        root.left.left=new Node(4);
        root.left.reight=new Node(5);
        root.reight.left=new Node(6);
        root.reight.reight=new Node(7);

        Node subRoot=new Node(2);
        subRoot.left=new Node(4);
        //subRoot.reight=new Node(5);

        System.out.println(isSubtrees(root, subRoot));

    }
}
