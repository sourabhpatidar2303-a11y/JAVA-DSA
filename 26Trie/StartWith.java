public class StartWith {
    static  class Node{
        Node children[]=new Node[26];
        boolean eow=false;
        int freq;
        Node(){
            for(int i=0;i<children.length;i++){
                children[i]=null;            
            }
            freq=1;
        }
    }
        public static Node root=new Node();
        public static  void insert(String word){
            Node curr =root;
            for(int level=0;level<word.length();level++){
                int idx=word.charAt(level)-'a';
                if(curr.children[idx]==null){
                    curr.children[idx]=new Node();
                }else{
                    curr.children[idx].freq++;
                }
                curr=curr.children[idx];
            }
            curr.eow=true;
        }
    
        public static boolean startsWith(String prefix,Node root){
            
            for(int i=0;i<prefix.length();i++){
                int idx=prefix.charAt(i)-'a';
                if(root.children[idx]==null){
                    return false;
                }
                root=root.children[idx];
            }
            return true;
        }
    public static void main(String[] args) {
        String arr[]={"apple","app","mango","man","women"};

        for(int i=0;i<arr.length;i++){
            insert(arr[i]);
        }
        String prefix="appa";

        System.out.println(startsWith(prefix, root));
    }
}
