package recursion.gfg;

public class ConsecutiveStrings {
    public static void main(String[] args){
        // Input
        String s = "aabccba";//"geeks for geeks is best";//"aaaaabbbbbb";
        // Printing original string
        System.out.println("Input : " + s);
        // Printing result
        System.out.println("Output : " +                        deleteConsecutiveStrings(s));
    }
    public static String deleteConsecutiveStrings(String s){
      if(s.length() == 0 || s.length() == 1){
        return s;
      }
      String news="";
      for (int i=1;i<s.length();i++){
        if(s.charAt(i-1) !=s.charAt(i)){
          news+=s.charAt(i-1);
        }
      }
      if(s.charAt(s.length()-2)!=s.charAt(s.length()-1)){
          news += s.charAt(s.length()-1);
      }
      return news;
    }
}
