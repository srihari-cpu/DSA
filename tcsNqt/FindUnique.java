package tcsNqt;

public class FindUnique {
    public static void main(String[] args) {
        int[] arr = {5,3,2,3,2,5,6};
        System.out.println(unique(arr));
    }
    public static int unique(int[] arr){
        int unique = 0;
        for(int i=0;i<arr.length;i++){
            unique^=arr[i];
        }
        return unique;
    }
}
