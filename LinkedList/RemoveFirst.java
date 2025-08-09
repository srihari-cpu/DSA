package LinkedList;

public class RemoveFirst {
    public static void main(String[] args) {
        Node2 head=new Node2(10);
        head.next=new Node2(20);
        head.next.next=new Node2(30);
        head.next.next.next=new Node2(40);
        head=head.next;
//        printLL(head);
        removeLastLL(head);
    }
    public static void removeLastLL(Node2 head){
        Node2 temp=head;
        while(temp.next.next!=null && temp.next!=null ){
            temp=temp.next;
        }
        temp.next=null;
        printLL(head);
    }
    public static void printLL(Node2 head){
        Node2 temp=head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
}
class Node2{
    int data;
    Node2 next;
    Node2(int data){
        this.data=data;
        this.next=null;
    }
}
