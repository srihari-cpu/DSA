package LinkedList.LinkedListByKK;


public class DLL {
    private Node head;
    private Node tail;

    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;
        node.prev = null;
        if(head!=null) {
            head.prev = node;
        }
        head = node;
    }
    public Node find(int  val){
        Node temp = head;
        while(temp!=null) {
            if (temp.value == val) {
                return temp;
            }
            temp=temp.next;
        }
        return null;
    }
    public void insert(int after,int val ){
        Node p = find(after);
        if(p == null){
            System.out.println("Node doesn't exist");
            return;
        }
        Node node = new Node(val);
        node.next = p.next;
        p.next = node;
        node.prev = p;
        if(node.next!=null){
            node.next.prev = node;
        }
    }
    public void insertLast(int val){
        if(head == null){
            //if list is empty
            insertFirst(val);
            return;
        }
        Node node  = new Node(val);
        Node temp = head;
        while (temp.next!=null){
            temp=temp.next;
        }
        temp.next = node;
        node.prev = temp;
    }
    public void display(){
        Node temp = head;
        Node last = null;
        while(temp!=null){
            System.out.print(temp.value + " --> ");
            last = temp;
            temp = temp.next;
        }
        System.out.println("END");
        System.out.println("Print in Reverse");
        while(last!=null){
            System.out.print(last.value + " --> ");
            last = last.prev;
        }
        System.out.println("Start");
    }

    private class Node{
        int value;
        Node next;
        Node prev;
        Node(int value){
            this.value=value;
        }
        Node(Node prev,int value,Node next){
            this.prev = prev;
            this.value = value;
            this.next = next;
        }
    }
}
