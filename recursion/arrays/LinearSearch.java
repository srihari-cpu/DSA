package recursion.arrays;

import java.util.ArrayList;
import java.util.List;

public class LinearSearch {
    public static void main(String[] args) {
        int[] arr={1,7,2,7,0,9,2};
        int k=2;
        System.out.println(searchFromFirst(arr,k,0));
        System.out.println(searchFromLast(arr,k,arr.length-1));
        findAllIndex(arr,k,0);
        System.out.println(res);
        System.out.println(findAllIndexe(arr,k,0,new ArrayList<>()));
        System.out.println(usingHelper(arr,k));
    }
    public static ArrayList usingHelper(int[] arr,int k){
        return findAllIndexe(arr,k,0,new ArrayList<>());
    }

    public static int searchFromFirst(int[] arr,int k,int index){
        if(arr[index]==k){
            return index;
        }else{
            return (index<arr.length-1) ? searchFromFirst(arr,k,index+1) : -1;
        }
    }
    public static int searchFromLast(int[] arr,int k,int index){
        if(arr[index]==k){
            return index;
        }
        return (index>=0)?searchFromFirst(arr,k,index-1):-1;
    }

    static List<Integer> res = new ArrayList<>();
    public static void findAllIndex(int[] arr,int k ,int index){
        if(index == arr.length){
            return;
        }
        if(arr[index]==k){
            res.add(index);
        }
        findAllIndex(arr,k,index+1);
    }

    public static ArrayList<Integer> findAllIndexe(int[] arr,int k ,int index,ArrayList<Integer> list){
        if(index == arr.length){
            return list;
        }
        if(arr[index]==k){
            list.add(index);
        }
        return findAllIndexe(arr,k,index+1,list);
    }
}
