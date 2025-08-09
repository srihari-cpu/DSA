package recursion;

import java.util.ArrayList;
import java.util.List;

public class Permutation {
    public static void main(String[] args) {
        String str = "abc";
        permutation("",str);
        System.out.println(permutationList("",str));
        System.out.println(permutationCount("",str));
        System.out.println(permutationCountAnother(str));
    }

    public static void permutation(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        int len = p.length();
        for(int i=0;i<=len;i++){
            String first = p.substring(0,i);
            String second = p.substring(i,len);
            String result = first+ch+second;
            permutation(result,up.substring(1));
        }
    }

    public static ArrayList<String> permutationList(String p,String up){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);
        int len = p.length();
        ArrayList<String> res = new ArrayList<>();
        for(int i=0;i<=len;i++){
            String first = p.substring(0,i);
            String second = p.substring(i,len);
            String result = first+ch+second;
            res.addAll(permutationList(result, up.substring(1)));
        }
        return res;
    }

    public static int permutationCount(String p,String up){
        if(up.isEmpty()){
            return 1;
        }
        char ch = up.charAt(0);
        int len = p.length();
        int count = 0;
        for(int i=0;i<=len;i++){
            String first = p.substring(0,i);
            String second = p.substring(i,len);
            String result = first+ch+second;
            count = count + permutationCount(result,up.substring(1));
        }
        return count;
    }

    public static int permutationCountAnother(String str){
        //another method
        int totalLength = str.length();
        int count = 1;
        while(totalLength>=1){
            count = count * totalLength;
            totalLength=totalLength-1;
        }
        return count;
    }
}
