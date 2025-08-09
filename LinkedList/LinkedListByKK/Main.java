package LinkedList.LinkedListByKK;

public class Main {
    public static void main(String[] args) {
        LL ll = new LL();
        ll.insertFirst(4);
        ll.insertFirst(3);
        ll.insertFirst(2);
        ll.insertFirst(1);
        ll.insertFirst(0);
//        ll.insertLast(5);
//        ll.insert(2,23);
//        ll.display();
//        ll.deleteFirst();
//        ll.display();
//        ll.deleteLast();
//        ll.display();
//        ll.delete(2);
//        ll.display();
        ll.insertRec(3,999);
        ll.display();

        /*
        DLL list = new DLL();
        list.insertFirst(2);
        list.insertFirst(4);
        list.insertFirst(5);
        list.insertFirst(1);
        list.insertFirst(7);
//        list.display();
        list.insertLast(999);
        list.insert(67,99);
        list.display();
         */

        /*
        CLL list = new CLL();
        list.insert(2);
        list.insert(4);
        list.insert(5);
        list.insert(1);
        list.insert(7);
        list.display();
        list.delete(1);
        list.display();

         */
    }
}
