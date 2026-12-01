public class DiameterOfTrees{
    static class Node{
        int data;
        Node left,reight;

        public Node(int data){
            this.data=data;
            this.left=null;
            this.reight=null;
        }
    }
    public static int height(Node root){
        if(root==null){
            return 0;
        }

        int lh=height(root.left);
        int rh=height(root.reight);
        return Math.max(lh, rh)+1;
    }
    public static int diameter(Node root){
        if(root==null){
            return 0;
        }
        int ldiam=diameter(root.left);
        int lh=height(root.left);
        int rdiam=diameter(root.reight);
        int rh=height(root.reight);

        int selfDiameter=lh+rh+1;

        return Math.max(selfDiameter, Math.max(rdiam, ldiam));
    }
    public static void main(String[] args) {
        Node root=new Node(1);
        root.left=new Node(2);
        root.reight=new Node(3);
        root.left.left=new Node(4);
        root.left.reight=new Node(5);
        root.reight.left=new Node(6);
        root.reight.reight=new Node(7);

        System.out.println(diameter(root));

    }
}