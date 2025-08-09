package tcsNqt;

import java.util.Arrays;

public class ChocolateFactoryPacking {
    public static void main(String[] args) {
//        input --> N=8 and arr = [4,5,0,1,9,0,5,0].
//        output --> 4 5 1 9 5 0 0 0
//        input --> N = 6 and arr = [6,0,1,8,0,2]
//        output --> [6, 1, 8, 2, 0, 0]
        int n = 6;
        int[] arr = {6,0,1,8,0,2};
        int[] res = sort(n,arr);
        System.out.println(Arrays.toString(res));
    }
    public static int[] sort(int n,int[] arr){
        int[] res = new int[n];
        int s = 0;
        int e = n-1;
        int k = 0;
        for(int i=0;i<n;i++){
            if(s<=e) {
                if (arr[i] != 0) {
                    res[s] = arr[i];
                    s++;
                } else {
                    res[e] = arr[i];
                    e--;
                }
            }
        }
        return res;
    }
}
