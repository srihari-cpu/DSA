package LinkedList.LinkedListByKK;

public class LL {
    private Node head;
    private Node tail;
    private int size;

    LL(){
        this.size = 0;
    }
    public void insertFirst(int val){
        Node temp = new Node(val);
        temp.next = head;
        head = temp;
        if(tail == null){
            tail = head;
        }
        size+=1;
    }
    public void insert(int index, int val){
        if(index == 0){
            insertFirst(val);
            return;
        }
        if(index == size){
            insertLast(val);
        }
        Node temp = head;
        for(int i = 1 ;i<index;i++){
            temp = temp.next;
        }
        Node node = new Node(val,temp.next);
        temp.next = node;
        size+=1;

    }
    public void insertLast(int val){
        if(tail==null){
            insertFirst(val);
            return;
        }
        Node node = new Node(val);
        tail.next = node;
        tail = node;
        size+=1;
    }
    public void display(){
        Node temp = head;
        while (temp!=null){
            System.out.print(temp.value + " --> ");
            temp=temp.next;
        }
        System.out.println("End");
    }
    public int deleteFirst(){
        int val = head.value;
        head=head.next;
        if(head == null){
            tail = null;
        }
        size-=1;
        return val;
    }
    public int deleteLast(){
        if(size<=1){
            return deleteFirst();
        }
        int val = tail.value;
        Node secondLast = get(size - 2);
        tail = secondLast;
        tail.next = null;
        return tail.value;
    }
    public int delete(int index){
        if(index == 0){
            return deleteFirst();
        }
        if(index == size-1){
            return deleteLast();
        }
        Node prev = get(index-1);
        int val = prev.next.value;
        prev.next= prev.next.next;
        return val;
    }
    public Node find(int value){
        Node temp = head;
        while (temp!=null){
            if(temp.value == value){
                return temp;
            }
        }
        return null;
    }
    public Node get(int index){
        Node temp = head;
        for (int i=0;i<index;i++){
            temp = temp.next;
        }
        return temp;
    }
    public void insertRec(int index,int value){
        recur(index,value,head);
    }
    private void recur(int index, int value, Node head) {
        //base case
        if(index == 1){
            Node node = new Node(value);
            node.next = head.next;
            head.next = node;
            return;
        }

        //recursive case
        recur(index-1,value,head.next);
    }

    //----------Questions---------
    //remove duplicates
    public void removeDuplicate(){
        Node node = head;
        while(node.next != null){
            if(node.value == node.next.value){
                node.next = node.next.next;
                size-=1;
            }else{
                node = node.next;
            }
        }
        tail = node;
        tail.next = null;
    }

    //merge
    public static LL merge(LL first1 ,LL second1){
        Node first = first1.head;
        Node second = second1.head;
        LL res = new  LL();
        while(first != null && second != null){
            if(first.value <= second.value){
                res.insertLast(first.value);
                first = first.next;
            }else{
                res.insertLast(second.value);
                second = second.next;
            }
        }
        while(first != null){
            res.insertLast(first.value);
            first = first.next;
        }
        while(second != null){
            res.insertLast(second.value);
            second = second.next;
        }
        return res;
    }

    //has Cycle
    public static boolean hasCycle(Node node){
        Node fast = node;
        Node slow = node;
        while (fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow){
                return true;
            }
        }
        return false;
    }

    //length of cycle
    public static int lengthCycle(Node head){
        Node fast = head;
        Node slow = head;
        while (fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow){
                Node temp = slow;
                int length = 0;
                do{
                    temp = temp.next;
                    length++;
                }while (temp != null);
                return length;
            }
        }
        return 0;
    }

    public static Node detectNode(Node head){
        int length = 0;
        Node fast = head;
        Node slow = head;
        while (fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow){
                length = lengthCycle(slow);
                break;
            }
        }
        if(length == 0){
            return null;
        }
        Node f = head;
        Node s = head;
        while(length>0){
            s=s.next;
            length--;
        }
        while(f != s){
            f = f.next;
            s = s.next;
        }
        return s;
    }

    public boolean isHappy(int n) {
        int fast = n;
        int slow = n;
        do{
            slow = findSquare(slow);
            fast = findSquare(findSquare(fast));
        }while (fast != slow);
        if (slow == 1){
            return true;
        }
        return false;
    }

    private int  findSquare(int num){
        int sum = 0;
        while(num > 0){
            int rem = num % 10;
            sum += rem * rem;
            num = num/10;
        }
        return sum;
    }

    public static void main(String[] args) {
//        LL list = new LL();
//        list.insertLast(1);
//        list.insertLast(1);
//        list.insertLast(2);
//        list.insertLast(3);
//        list.insertLast(3);
//        list.insertLast(4);
//        list.display();
//        list.removeDuplicate();
//        list.display();

        LL first = new LL();
        first.insertLast(1);
        first.insertLast(3);
        first.insertLast(5);

        LL second = new LL();
        second.insertLast(1);
        second.insertLast(2);
        second.insertLast(9);
        second.insertLast(14);
        LL res = LL.merge(first,second);

        LL cyclic = new LL();
        cyclic.insertLast(1);
        cyclic.insertLast(2);
        cyclic.insertLast(3);
        cyclic.insertLast(4);
        cyclic.insertLast(5);
        cyclic.insertLast(6);
        cyclic.insertLast(7);
        cyclic.insertLast(8);
        System.out.println(lengthCycle(cyclic.head));
    }

    private class Node{
        private int value;
        private Node next;

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }
}
