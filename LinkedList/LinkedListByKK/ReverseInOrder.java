package LinkedList.LinkedListByKK;

public class ReverseInOrder {
    public static void main(String[] args) {
        ListNode n = new ListNode(1);
        n.next =new ListNode(2);
        n.next.next =new ListNode(3);
        n.next.next.next =new ListNode(4);
        n.next.next.next.next =new ListNode(5);
//        n.next.next.next.next.next =new ListNode(2);
        reverseInOrder(n,2,5);


    }

    public static ListNode reverseInOrder(ListNode head,int left,int right){
        ListNode l = head;
        ListNode m = l;
        ListNode r = head;
        while(l != null){
            if(l.next.val == left){
                break;
            }
            l = l.next;
        }
        while(r != null){
            if(r.val == right){
                break;
            }
            r = r.next;
        }
        ListNode rev = reverse(l.next);
        l.next = rev;
        while(rev!=null){
            rev = rev.next;
        }
        rev=r;
        l=m;
        return l;
    }

    public static ListNode reverse(ListNode head){
        if(head == null){
            return head;
        }
        ListNode prev = null;
        ListNode curr = head;
        ListNode next = head.next;
        while(curr != null){
            curr.next = prev;
            prev = curr;
            curr = next;
            if(next.next!=null){
                next = next.next;
            }
        }
        return prev;
    }

    public static void printLL(ListNode head){
        while(head!=null){
            System.out.print(head.val+ " --> ");
            head=head.next;
        }
    }
    private static class ListNode{
        int val;
        ListNode next;
        ListNode(){

        }
        ListNode(int val){
            this.val = val;
            this.next = null;
        }
    }
}
