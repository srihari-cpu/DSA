package LinkedList;

public class FindElement {
    public static void main(String[] args) {
        Node head=new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next.next=new Node(40);
//        findIdx(head,10);
        findIdxrecursive(head,70,0);
    }

    public static void findIdxrecursive(Node head,int target,int c){
        //base Case
        if(head.next==null){
            System.out.println("Element Not Found");
            return;
        }

        //recursive Case
        if(head.data==target){
            System.out.println("Element Found at index : "+c);
        }else{
            findIdxrecursive(head.next,target,++c);
        }
    }

    public static void findIdx(Node head,int target){
        int c=0;
        Node temp=head;
        while (temp!=null){
            if(temp.data==target){
                System.out.println("Element Found at index : "+c);
                return;
            }
            temp=temp.next;
            c++;
        }
        System.out.println("Element Not Found");
    }
}