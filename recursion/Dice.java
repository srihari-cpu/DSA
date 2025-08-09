package recursion;

import java.util.ArrayList;

public class Dice {
    public static void main(String[] args) {
//        System.out.println(diceList("",4));
//        System.out.println(diceCount("",4));
        dice("",4);
    }
    static void dice(String p,int target){
        if(target==0){
            System.out.println(p);
            return;
        }
        for(int i=1;i<=target;i++){
            dice(p+i,target-i);
        }
    }
    static  ArrayList<String> diceList(String p, int target){
        if(target==0){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> res = new ArrayList<>();
        for(int i=1;i<=6 && i<=target;i++){
            res.addAll(diceList(p+i,target-i));
        }
        return res;
    }
    static int diceCount(String p,int target){
        if(target==0){
            return 1;
        }
        int couunt = 0;
        for(int i=1;i<=6 && i<=target;i++){
            couunt+=diceCount(p+i,target-i);
        }
        return couunt;
    }
}
