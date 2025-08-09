package LinkedList;

public class RemoveNth {
    public static void main(String[] args) {
        Node head = new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next.next=new Node(40);
        head.next.next.next.next=new Node(50);
        removeNth(head,1);
//        printLL(head);
//        removeNthFromLast(head,2);
    }

    static void removeNth(Node head,int n){
        int c=0;
        Node temp=head;
        if(c==n){
            head=temp.next;
            printLL(head);
            return;
        }
        while(temp!=null){
            if((c+1)==n){//3
                temp.next=temp.next.next;
            }
            if((c+1)==n && temp.next==null){
                temp.next=null;
            }
            temp=temp.next;
            c++;
        }
        printLL(head);
    }
    static void removeNthFromLast(Node head,int n){
        int c=0;
        int len=len(head);
        n=len-n;
        Node temp=head;
        while(temp!=null){
            if((c+1)==n){//3
                temp.next=temp.next.next;
                printLL(head);
                return;
            }
            if((c+1)==n && temp.next==null){
                temp.next=null;
                printLL(head);
                return;
            }
            temp=temp.next;
            c++;
        }
        printLL(head);
    }
    static int len(Node head){
        Node temp=head;
        int count=0;
        while(temp!=null){
            temp=temp.next;
            count++;
        }
        return count;
    }


    static void printLL(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
}
