package arrayList;
import java.util.ArrayList;
public class Demo {
    public static void main(String args[]){
        ArrayList<Integer> obj=new ArrayList<>();
        obj.add(2);
        obj.add(5);
        obj.add(10);

        obj.add(12);
        obj.add(6);
        System.out.println(obj.get(1));
//        reverse(obj);
//        maximum(obj);
//        minimum(obj);
//        swap(obj,1,3);
    }

    public static void swap(ArrayList<Integer> list,int ind1,int ind2){
        int temp=list.get(ind1);
        list.set(ind1,list.get(ind2));
        list.set(ind2,temp);
        System.out.print(list);
    }
    public static void reverse(ArrayList<Integer> list){
        int len=list.size();
        for(int i=len-1;i>=0;i--){
            System.out.print(list.get(i) + " ");
        }
    }
    public static void maximum(ArrayList<Integer> list){
        int len=list.size();
        int max=Integer.MIN_VALUE;
        for(int i=0;i<len;i++){
            if(max<list.get(i)){
                max=list.get(i);
            }
        }
        System.out.println(max);
    }
    public static void minimum(ArrayList<Integer> list){
        int len=list.size();
        int min=Integer.MAX_VALUE;
        for(int i=0;i<len;i++){
            if(min>list.get(i)){
                min=list.get(i);
            }
        }
        System.out.println(min);
    }
}
