package math;

import java.util.Arrays;

public class FindUnique {
    public static void main(String[] args) {
        System.out.println(ans(new int[]{2, 4, 2, 4, 6}));

    }
    static int ans(int[] arr){
        int unique=0;
        for(int n:arr){
            unique^=n;
        }
        return unique;
    }
}
