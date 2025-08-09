 package LinkedList;

public class ReverseLL {
    public static void main(String[] args) {
        Node head = new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        reverse(head);
    }
    public static Node reverseList(Node head) {
        Node prev = null;
        Node current = head;
        while (current != null) {
            Node nextNode = current.next; // Temporarily store next node
            current.next = prev; // Reverse the link
            prev = current; // Move prev to current node
            current = nextNode; // Move current to next node
        }
        return prev; // prev becomes the new head
    }


    public static void reverse(Node head){
        Node prev=null;
        Node curr=head;
        while(curr!=null){
            Node nn=curr.next;
            curr.next=prev;
            prev=curr;
            curr=nn;
        }
        printLL(prev);
    }

    public static void printLL(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
}
