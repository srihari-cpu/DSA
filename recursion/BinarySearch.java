package recursion;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8,9};
        int k = 7;
        System.out.println(binarySearch(arr,k,0,arr.length-1));

    }
    public static int binarySearch(int[] arr,int k,int start,int end){
        if(start > end){
            return -1;
        }
        int mid=(start+end)/2;
        if(arr[mid]==k){
            return mid;
        }
        if(arr[mid]<k){
            return binarySearch(arr,k,mid+1,end);
        }
        return binarySearch(arr,k,start,mid-1);
    }
}
