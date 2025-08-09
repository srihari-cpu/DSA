package recursion.gfg;

public class LengthOfString {
    public static void main(String[] args) {
        System.out.println(length("srihari"));
    }
    public static int length(String str){
        if(str.isEmpty()){
            return 0;
        }
        return 1 + length(str.substring(1));
    }
}
