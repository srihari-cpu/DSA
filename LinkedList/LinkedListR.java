package LinkedList;

public class LinkedListR {
    public static void addLast(Node head){
        Node temp=head;
        while(temp.next!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
        temp.next=new Node(50);
        System.out.println(temp.data);
        System.out.println(temp.next.data);
    }
    public static void main(String[] args) {
        Node head=new Node(10);
//        System.out.println(head.data);
        Node newNode=new Node(20);
        head.next=newNode;
//        System.out.println(head.next.data);
        newNode.next=new Node(30);
        newNode.next.next=new Node(40);
        addLast(head);
    }
}

class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}