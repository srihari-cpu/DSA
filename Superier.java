public class Superier {
    public static void main(String[] args) {
        int[] arr = {8,10,6,2,9,7};
        int[] arr2 = {1,8,5,0,6};
        System.out.println(findNumberOfSuperier(arr2));
    }
    public static int findNumberOfSuperier(int[] arr){
        int count = 0;
        int min = Integer.MIN_VALUE;
        for(int i = arr.length-1;i>=0;i--){
            if(arr[i]>min){
                count++;
                min = arr[i];
            }
        }
        return count;
    }
}
