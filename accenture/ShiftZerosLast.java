package accenture;

import java.util.Arrays;

public class ShiftZerosLast {
    public static void main(String[] args) {
     int[] arr = {1,0,2,0,3,0,3,6,20,0,0};
     int[] res = new int[arr.length];
     int s=0;
     int e=arr.length-1;
     for(int i=0;i<res.length;i++){
         if(arr[i]>0){
             res[s]=arr[i];
             s++;
         }else{
             res[e]=arr[i];
             e--;
         }
     }
     System.out.println(Arrays.toString(res));
    }
}
