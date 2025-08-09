package accenture;

public class RGB {
    public static void main(String[] args) {
        String s1 ="RRRBGBRBBB";
        String s2 = "BBBRR";
        System.out.println(find(s1,s2));
    }
    public static int find(String s1,String s2){
        int s = 1;
        int c = 0;
        for(int i =0;i<s2.length();i++){
           if(s1.charAt(c) == s2.charAt(i)){
               c++;
               s++;
           }
        }
        return s;
    }
}
