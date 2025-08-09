package array;
import java.util.ArrayList;
import java.util.Arrays;

public class Union {
    public static void main(String[] args) {
        int[] arr1 = {1,2,3,4,5};
        int[] arr2 = {1,2,8,3,6};
        System.out.println(Arrays.toString(union(arr1,arr2)));
    }
    public static int[] union(int[] arr1,int[] arr2){
        ArrayList<Integer> res = new ArrayList<>();
        for(int i =0;i<arr1.length;i++){
            if(!res.contains(arr1[i])){
                res.add(arr1[i]);
            }
        }
        for(int i =0;i<arr2.length;i++){
            if(!res.contains(arr2[i])){
                res.add(arr2[i]);
            }
        }
        int[] ans = new int[res.size()];
        int s = 0;
        for(int val : res){
            ans[s] = val;
            s++;
        }

        Arrays.sort(ans);
        return ans;
    }
}
