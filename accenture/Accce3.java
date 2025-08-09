package accenture;
import java.util.Arrays;
public class Accce3 {
    public static void main(String[] args) {
        int[] arr = {4,5,2,25};//5,7,-1,-1,-1
        System.out.println(Arrays.toString(findHigh(arr)));
    }
    public static int[] findHigh(int[] arr){
        int[] res = new int[arr.length];
        if(arr.length==1){
            res[0] = -1;
            return res;
        }
        for(int i=0;i<arr.length-1;i++){
            int curr = arr[i];
            for(int j=i+1;j<arr.length;j++){
                if(curr < arr[j]){
                    res[i]=arr[j];
                    break;
                }else{
                    res[i]=-1;
                }
            }
        }
        res[arr.length-1]=-1;
        return res;
    }
}
