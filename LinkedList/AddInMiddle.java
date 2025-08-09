package LinkedList;

public class AddInMiddle {
    public static void main(String[] args) {
        Node1 head=new Node1(10);
        head.next=new Node1(20);
        head.next.next=new Node1(30);
        head.next.next.next=new Node1(40);
        int len=lengthLL(head);
        int half=len/2;
        System.out.println(half);
        addInMiddle(head,half);
    }

    public static void addInMiddle(Node1 head,int half){
        Node1 temp=head;
        int c=1;
        while(temp!=null){
            temp=temp.next;
            c++;
            if(c==half){
                Node1 n=new Node1(205);
                n.next=temp.next;
                temp.next=n;
            }

        }
        printLL(head);
    }

    public static int lengthLL(Node1 head){
        int count=0;
        Node1 temp=head;
        while(temp!=null){
            temp=temp.next;
            count++;
        }
        return count;
    }

    public static void printLL(Node1 head){
        Node1 temp=head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
}

class Node1{
    int data;
    Node1 next;
    Node1(int data){
        this.data=data;
        this.next=null;
    }
}
