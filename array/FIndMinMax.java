package array;

public class FIndMinMax {
    public static void main(String[] args) {
        int[] arr = {1,72,3,4,5,6,7};
        findMinMax(arr);
    }
    public static void findMinMax(int[] arr){
        int n = arr.length,i,min,max;
        if(n%2 == 0){
            if(arr[0] > arr[1]){
                max = arr[0];
                min = arr[1];
            }else{
                max = arr[1];
                min = arr[0];
            }
            i = 2;
        }else{
            min = arr[0];
            max = arr[0];
            i = 1;
        }
        while(i < n-1){
            if(arr[i] > arr[i+1]){
                if(arr[i] > max){
                    max = arr[i];
                }
                if(arr[i+1] < min){
                    min = arr[i+1];
                }
            }else{
                if(arr[i+1] > max){
                    max = arr[i+1];
                }
                if(arr[i] < min){
                    min = arr[i];
                }
            }
            i += 2;
        }
        System.out.println("The Minimum Number is : "+min);
        System.out.println("The Maximum Number is : "+max);
    }
}
