package tcsNqt;

import exceptionHandling.Main;

import java.util.*;

public class Day2Shift2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();;
        int q = sc.nextInt();
        int r = sc.nextInt();
        System.out.println(pattern(p,q,r));
    }
    public static int pattern(int p,int q,int r){
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(p);
        arr.add(q);
        arr.add(r);
        Collections.sort(arr);
        if(arr.get(0).equals(arr.get(1)) && arr.get(1).equals(arr.get(2))){
            return 0;
        }
        int step = 0;
        while (true){
            arr.set(0,arr.get(0)+1);
            arr.set(1,arr.get(1)+1);
            arr.set(2,arr.get(2)-1);
            step+=1;
            Collections.sort(arr);
            if(arr.get(0).equals(arr.get(1)) && arr.get(1).equals(arr.get(2))){
                return step;
            }
            if(arr.get(0).equals(arr.get(1)) && (arr.get(1)+1) ==arr.get(2) ||
                    arr.get(1).equals(arr.get(2)) && (arr.get(0)+1) == arr.get(1) ){
                return -1;
            }
        }
    }
}
