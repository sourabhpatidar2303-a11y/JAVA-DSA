import java.util.*;

public class LargestBSTinBT {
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

    static class Info{
        boolean isBST;
        int size;
        int min;
        int max;

        public Info(boolean isBST,int size,int min,int max){
            this.isBST=isBST;
            this.size=size;
            this.min=min;
            this.max=max;
        }
    }
    static int maxBST=0;

    public static Info largerstBST(Node root){
        if(root==null){
            return new Info(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE);
        }

        Info infOfleft=largerstBST(root.left);
        Info infOfright=largerstBST(root.reight);
        int size=infOfleft.size+infOfright.size+1;
        int min=Math.min(root.data,Math.min(infOfleft.min, infOfright.min));
        int max=Math.max(root.data,Math.max(infOfleft.max, infOfright.max));
        if(root.data>=infOfright.min  ||  root.data<=infOfleft.max){
            return new Info(false, size, min, max);
        }

        if(infOfleft.isBST&&infOfright.isBST){
            maxBST=Math.max(maxBST, size);
            return new Info(true, size, min, max);
        }
        return new Info(false, size, min, max);

    }

    
    public static void main(String[] args) {
        Node root=new Node(50);
        root.left=new Node(30);
        root.left.left=new Node(5);
        root.left.reight=new Node(20);

        root.reight=new Node(60);
        root.reight.left=new Node(45);
        root.reight.reight=new Node(70);
        root.reight.reight.left=new Node(65);
        root.reight.reight.reight=new Node(80);


        Info info=largerstBST(root);
        System.out.println("largest size of BST :"+maxBST);


    }    
}
