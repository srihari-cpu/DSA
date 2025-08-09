package array;

import java.util.Arrays;

public class MergeArrayWithOutNewArray {
    public static void main(String[] args) {
        int[] n1 = {1,4,7,8};
        int[] n2 = {2,3,6,9};
        merge(n1,n2);
        System.out.println(Arrays.toString(n1));
        System.out.println(Arrays.toString(n2));
    }
    public static void merge(int[] n1,int[] n2){
        int p1 = 0;
        int p2 = 0;
        while(p1<n1.length){
            if(n1[p1]<n2[p2]){
                p1++;
            }else{
                int temp = n1[p1];
                n1[p1] = n2[p2];
                n2[p2] = temp;
                p1++;
                Arrays.sort(n2);
            }
        }
    }
}
