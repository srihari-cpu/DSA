package recursion.arrays;

public class RBS {
    public static void main(String[] args) {
        int[] arr={5,6,7,8,9,1,2,3};
        System.out.println(search(arr,8,0,arr.length-1));

    }
    public static int search(int[] arr,int k,int s,int e){
        if(s>e){
            return -1;
        }
        int mid=s+(e-s)/2;
        if(k==arr[mid]){
            return mid;
        }
        if(arr[s]<arr[mid]){
            if(k>arr[s] &k<arr[mid]){
                return search(arr,k,s,mid-1);
            }else{
                return search(arr,k,mid+1,e);
            }
        }
        if(k>arr[mid] & k<arr[e]){
            return search(arr,k,mid+1,e);
        }else{
            return search(arr,k,s,mid-1);
        }
    }
}
