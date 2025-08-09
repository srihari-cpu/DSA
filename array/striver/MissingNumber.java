package array.striver;

public class MissingNumber {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        System.out.println(missingNumber(arr));
    }
    //brutefore solution
    public static int missingNumber(int[] arr){
        for(int i = 1; i< arr.length;i++){
            int flag = 0;
            for(int j = 0 ;j<arr.length;j++){
                if(arr[j] == i){
                    flag = 1;
                    break;
                }
            }
            if(flag != 1){
                return i;
            }
        }
        return arr.length+1;
    }
}
