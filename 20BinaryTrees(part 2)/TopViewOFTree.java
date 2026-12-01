import java.util.*;;

public class TopViewOFTree {
    static class Node{
        int data;
        Node left,reight;

        public Node(int data){
            this.data=data;
            this.left=null;
            this.reight=null;
        }
    }

    static class Info{
        Node node;
        int hd;
        Info(Node node,int hd){
            this.node=node;
            this.hd=hd;
        }
    }
    public static void topView(Node root){
        Queue<Info>q=new LinkedList<>();
        HashMap<Integer,Node>map=new HashMap<>();

        int max=0,min=0;
        q.add(new Info(root, 0));
        q.add(null);

        while (!q.isEmpty()) {
            Info curr=q.remove();
            if(curr==null){
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }
            }else{
                if(!map.containsKey(curr.hd)){
                    map.put(curr.hd, curr.node);
                }

                if(curr.node.left!=null){
                    q.add(new Info(curr.node.left, curr.hd-1));
                    min=Math.min(min, curr.hd-1);
                }
                if(curr.node.reight!=null){
                    q.add(new Info(curr.node.reight, curr.hd+1));
                    max=Math.max(max, curr.hd+1);
                }
            }            
        }
        for(int i=min;i<=max;i++){
            System.out.print(map.get(i).data+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Node root=new Node(1);
        root.left=new Node(2);
        root.reight=new Node(3);
        root.left.left=new Node(4);
        root.left.reight=new Node(5);
        root.reight.left=new Node(6);
        root.reight.reight=new Node(7);
        topView(root);
    }
}
