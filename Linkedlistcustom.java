public class Linkedlistcustom {
    private class Node{
        private int value,index;
        private Node next;
        public Node(int value){
            this.value=value;
        }
        public Node(int value,Node next){
            this.value=value;
            this.next=next;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public Linkedlistcustom(){
        this.size=0;
    }
    public Node get(int index){
     Node node=head;
     for(int i=0;i<index;i++){
        node=node.next;
     }
     return node;
    }
    public Node find(int value) {
        Node node = head;
        while (node != null) {
            if (node.value == value) {
                return node;
            }
            node = node.next;
        }
        return null;
    }
    public void insertfirst(int value){
        Node node=new Node(value);
        node.next=head;
        head=node;

        if(tail==null){
            tail=head;

        }
        size+=1;
    }
    public void insert(int val, int index) {
        if (index == 0) {
            insertfirst(val);
            return;
        }
        if (index == size) {
            insertlast(val);
            return;
        }

        Node temp = head;
        for (int i = 1; i < index; i++) {
            temp = temp.next;
        }

        Node node = new Node(val, temp.next);
        temp.next = node;

        size++;
    }
    public void insertlast(int val){
        if(tail==null){
            insertfirst(val);
        }
        Node node=new Node(val);
        tail.next=node;
        tail=node;
        size++;
    }
    public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.value + " -> ");
            temp=temp.next;
        }
        System.out.println("END");
    }
    public int deletefirst(){
        int val=head.value;
        head=head.next;
        if(head==null){
            tail=null;
        }
        size--;
        return val;
    }
    public int deletelast(){
        if(size<=1){
            deletefirst();
        }
        Node secondlast=get(size-2);
        int val=tail.value;
        tail=secondlast;
        tail.next=null;
        size--;
        return val;

    }
    public int delete(int index){
        if(index==0){
            deletefirst();
        }
        if(index==size-1){
            deletelast();
        }
        Node prev=get(index-1);
        int val=prev.next.value;
        prev.next=prev.next.next;
        return val;
    }
   //insertion using recursion
    public void insertrecursion(int val,int index){
           
    }


    /*
    CALCULATING LENGTH OF CYCLE

    public class Solution {
    public int hasCycle(ListNode head) {
        ListNode fast=head;
        ListNode slow=head;
         int len=0;
        while( fast!=null && fast.next!=null){
          fast=fast.next.next;
          slow=slow.next;
          if(fast==slow){
            NodeList temp=slow;
           
            do{
                temp=temp.next;
                len++;
            }while(temp!=slow)
          }
        }
        return len;
    }
}

*/

    
    
    

    
    
    
    
    
    
    
    
}
