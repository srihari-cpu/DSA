package array.striver;

import java.util.ArrayList;
import java.util.Arrays;

public class RotateFirst {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};
        rotateWith(arr,7,3);

        System.out.println(Arrays.toString(arr));
    }
    //with using extra space that is temp array
    public static int[] rotate(int[] arr,int k,int d){
        d = d % k;
        int[] temp = new int[d];
        //rotate the first d
        for(int i=0;i<d;i++){
            temp[i]=arr[i];
        }
        //rotate the second part
        for(int i=0;i<k-d;i++){
            arr[i]=arr[3+i];
        }
        //rotate  the entire array
        int s=0;
        for(int i=k-d;i<k;i++){
            arr[i] =temp[s];
            s++;
        }
        return arr;
    }

    //without using extra space
    public static void rotateWith(int[] arr,int k,int d){
          for(int i=0;i<d/2;i++){
              int temp = arr[i];
              arr[i] = arr[d-1-i];
              arr[d-1-i] = temp;
          }
          System.out.println(Arrays.toString(arr));
          int s = 1;
          for(int i=d;i<(d+k)/2;i++){
              int temp = arr[i];
              arr[i] = arr[k-s];
              arr[k-s]=temp;
              s++;
          }
        System.out.println(Arrays.toString(arr));
          for(int i=0;i<k/2;i++){
              int temp = arr[i];
              arr[i] = arr[k-1-i];
              arr[k-1-i] = temp;
          }
        System.out.println(Arrays.toString(arr));
    }
}
