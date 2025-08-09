package accenture;

public class AbsoluteDifference {
    public static void main(String[] args) {
//        arr: 12 3 14 56 77 13
//        num: 13
//        diff: 2
//        Output:
//        3
        int[] arr = {12,3,14,56,77,13};
        int n = arr.length;
        int num =13,diff = 2;
        System.out.println(absDifference(arr,n,num,diff));
    }
    public static int absDifference(int arr[], int length, int num, int diff){

        int count = 0;
        for(int i = 0; i < length; i++){
            if(Math.abs(num - arr[i]) <= 2){//12 3 14 56 77 13
                count++;
            }
        }
        return count > 0 ? count : -1;
    }
}
