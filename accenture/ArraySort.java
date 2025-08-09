package accenture;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ArraySort {
    public static void main(String[] args) {
        //4,1,3,9,7
        //1,3,2
        //10-->1
        int[] arr = {10,9,8,7,6,5,4,3,2,1};
        sort(arr);

    }
    public static void sort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
