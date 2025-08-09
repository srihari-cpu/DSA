package array;

public class MissingNumber {
    public static void main(String[] args) {
        int[] num = {1,3,4,2};
        System.out.println(findMissing(num));
    }
    public static int findMissing(int[] arr){
        int n = arr.length;
        int sum = ((n+1)*(n+1+1))/2;
        for(int val : arr){
            sum-=val;
        }
        return sum;
    }
}
