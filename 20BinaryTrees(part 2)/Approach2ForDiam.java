public class Approach2ForDiam {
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
    public static int diameter2(Node root){
        if(root==null){
            return 0;
        }
        int ldiam=diameter2(root.left);
        int lh=height(root.left);
        int rdiam=diameter2(root.reight);
        int rh=height(root.reight);

        int selfDiameter=lh+rh+1;

        return Math.max(selfDiameter, Math.max(rdiam, ldiam));
    }
    
    static class Info{
        int diam;
        int ht;

        Info(int diam,int ht){
            this.diam=diam;
            this.ht=ht;
        }
    }
    public static Info diameter(Node root){
        if(root==null){
            return new Info(0, 0);
        }

        Info lInfo=diameter(root.left);
        Info rInfo=diameter(root.reight);
        
        int diam=Math.max(Math.max(lInfo.diam, rInfo.diam),lInfo.ht+rInfo.ht+1);
        int heigth=Math.max(rInfo.ht, lInfo.ht)+1;

        return new Info(diam, heigth);
    }
    public static void main(String[] args) {
        Node root=new Node(1);
        root.left=new Node(2);
        root.reight=new Node(3);
        root.left.left=new Node(4);
        root.left.reight=new Node(5);
        root.reight.left=new Node(6);
        root.reight.reight=new Node(7);

        System.out.println(diameter(root).diam);

    }
}
