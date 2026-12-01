public class LinkedList{
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next=null;

        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int data){
        // create a Node
        Node newNode=new Node(data);
        size++;
        if(head == null){
            head=tail=newNode;
            return;
        }
        // newNode pointer ko head point karva na he 
        newNode.next=head;
        //aab head ko newNode point karvana he
        head=newNode;
    }
    
    public void addlast(int data){
        // create a Node
        Node newNode=new Node(data);
        size++;
        if(head == null){
            head=tail=newNode;
            return;
        }
        tail.next=newNode;
        tail=newNode;
    }

    public void addmiddle(int idx,int data){
        if(idx==0){
            addFirst(data);
            return;
        }
        Node newNode=new Node(data);
        size++;
        Node temp=head;
        int i=0;
        while (i<idx-1) {
            temp=temp.next;
            i++;
        }
        newNode.next=temp.next;
        temp.next=newNode;
    }
    
    public int removeFirst(){
        if(size==0){
            System.out.println("ll is empty:");
            return Integer.MIN_VALUE;
        } else if(size==1){
            int val=head.data;
            head=tail=null;
            size=0;
            return val;
        }
        int val=head.data;
        head=head.next;
        size--;
        return val;

    }

    public int removeLast(){
        if(size==0){
           System.out.println("ll is empty:");
            return Integer.MIN_VALUE; 
        } else if(size==1){
            int val=head.data;
            head=tail=null;
            size=0;
            return val;
        }

        Node prev=head;
        for(int i=0;i<size-2;i++){
            prev=prev.next;
        }
        int val=prev.next.data;
        prev.next=null;
        tail=prev;
        size--;
        return val;
    }

    public int iterative(int key){
        int i=0;
        Node temp=head;
        while (temp!=null) {
            if(temp.data==key){
                return i;
            }
            temp=temp.next;
            i++;
        }
        return -1;
    }

    public int helper(Node head,int key){
        if(head==null){
            return -1;
        }

        if(head.data==key){
            return 0;
        }
        int idx=helper(head.next, key);
        if(idx==-1){
            return -1;
        }
        return idx+1;

    }

    public int recursiveSearch(int key){
        return helper(head, key);
    }

    public void reverse(){
        Node prev=null;
        Node curr=tail=head;
        Node next;

        while (curr!=null) {
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        head=prev;
    }

    public void removeNthFromEnd(int n){
        Node temp=head;
        // Node curr;
        int idx=size-n;
        for(int i=1;i<idx;i++){
            temp=temp.next;
        }
        // curr=temp.next;
        // int val=curr.data;
        // temp.next=curr.next;
        // System.out.println("remove value is:  "+val);
        temp.next=temp.next.next;
    }

    private Node findMiNode(Node head){
        Node slow=head;
        Node fast=head;

        while (fast!=null&&fast.next!=null) {
            slow=slow.next;
            fast=fast.next.next;
        }

        return slow;
    }

    public boolean checkpalinddrome(){
        //find mid node
        Node miNode=findMiNode(head);

        //2nd haif ko reverse karna he 
        Node prev=null;
        Node curr=miNode;
        Node next;
        while (curr!=null) {
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }

        Node right=prev;
        Node left=head;

        //check is equal or not 
        while (right!=null) {
            if(right.data!=left.data){
                return false;
            }
            right=right.next;
            left=left.next;
        }

        return true;
    }

    public static void print(){
        Node temp=head;
        while (temp!=null) {
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("null");
    }

    public static boolean checkCycle(){
        Node slow=head;
        Node fast=head;

        while (fast!=null&&fast.next!=null) {
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                return true;
            }
        }

        return false;
    }

    public static void removeCycle(){
        //detect cycle
        Node slow=head;
        Node fast=head;
        boolean cycle=false;
        while (fast!=null&&fast.next!=null) {
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                cycle=true;
                break;
            }
        }
        if(cycle==false){
            return;
        }
        //find meeting point
        slow=head;
        Node last=null;
        while (slow!=fast) {
            last=fast;
            slow=slow.next;
            fast=fast.next;
        }
        //last.next=null
        last.next=null;
    }
    public static void main(String args[]){

        head=new Node(1);
        Node temp=new Node(2);
        head.next=temp;
        head.next.next=new Node(3);
        head.next.next.next=temp;
        System.out.println( checkCycle());
        removeCycle();
        System.out.println(checkCycle());
        // LinkedList ll=new LinkedList();
        // ll.addlast(1);
        // ll.addlast(2);
        // ll.addlast(2);
        // ll.addlast(1);
        // ll.addmiddle(2, 3);
        //ll.print();
        //System.out.println("size of ll: "+size);
        // ll.removeFirst();
        // ll.print();
        // ll.removeLast();
        // ll.print();
        // System.out.println(size);
        // System.out.println(ll.iterative(4));
        // ll.removeNthFromEnd(3);
        // ll.print();
        //System.out.println(ll.recursiveSearch(5));
        // ll.reverse();
        // ll.print();
        //System.out.println(ll.chechpalinddrome());
        

       
        
        


    }


}