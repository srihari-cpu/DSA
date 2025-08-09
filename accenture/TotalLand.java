package accenture;

import java.util.Vector;

public class TotalLand {
    public static void main(String[] args) {
        int n = 3;
        System.out.println(total(n));
    }
    public static int total(int n){
        if(n == 1){
            return n;
        }
        Vector<Integer> v = new Vector<>();
        v.add(1);
        int total = 0;
        for(int i=2;i<n;i++){
            v.add(v.get(i-2)^i);
           // total += v.get(i-2);//for getting the sum area
        }
        //total += v.get(n-2);//adding the last former area also
        //System.out.println(total);
        int sum = 0;
        for (int s : v) {
            sum += s;
        }
        return sum;
    }
}
