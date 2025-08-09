package arrayList;
import java.util.*;
public class Sort {
    public static void main(String args[]){
        ArrayList<Integer> list= new ArrayList<>();
        list.add(3);
        list.add(2);
        list.add(7);
        list.add(1);
        list.add(5);
        System.out.println(list);
        //ascending order
        Collections.sort(list);
        System.out.println(list);
        //descending order
        Collections.sort(list,Collections.reverseOrder());
        System.out.println(list);
    }
}
