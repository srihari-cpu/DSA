package LinkedList;

public class BinaryToInteger {
    public static void main(String[] args) {
        Node head=new Node(1);
        head.next=new Node(0);
        head.next.next=new Node(0);
        head.next.next.next=new Node(1);
        System.out.println(getDecimalValue(head));
    }
    public static int getDecimalValue(Node head) {
        int res=0;
        int i=1;
        Node temp=head;
        while(temp!=null){
            if(temp.data==1){
                res= res+i;
            }
            i=i+i;
            temp=temp.next;
        }
        return res;
    }
}
