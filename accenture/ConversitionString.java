package accenture;
import java.util.Scanner;
public class ConversitionString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();  // AbCdEfG --> ABCDEFG, xYz --> xyz
        System.out.println(conversition(str));
    }
    public static String conversition(String str){
        if(str.length() == 1){
            return str;
        }
        int up_count = 0;
        int lo_count = 0;
        for(int i=0;i<str.length();i++){
            int ch = (int)str.charAt(i);
            if(ch >= 65 && ch <= 90){
                up_count += 1;
            }else{
                lo_count += 1;
            }
        }
        if(up_count>lo_count){
            return str.toUpperCase();
        }else {
            return str.toLowerCase();
        }
    }
}
