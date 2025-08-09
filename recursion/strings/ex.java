package recursion.strings;

public class ex {
    public static void main(String[] args) {
        String str="baccappld";
        skip("",str);
        System.out.println(skip2(str));
        System.out.println(skipApple(str));
        System.out.println(skipAppApple(str));
    }

    static String skipAppApple(String str){
        if(str.isEmpty()){
            return "";
        }
        str=str.toLowerCase();
        if(str.startsWith("app") & !str.startsWith("apple")){
            return skipApple(str.substring(3));
        }else {
            return str.charAt(0)+skipApple(str.substring(1));
        }
    }

    static String skipApple(String str){
        if(str.isEmpty()){
            return "";
        }
        str=str.toLowerCase();
        if(str.startsWith("apple")){
            return skipAppApple(str.substring(5));
        }else {
            return str.charAt(0)+skipAppApple(str.substring(1));
        }
    }

    static String skip2(String str){
        str=str.toLowerCase();
        if(str.isEmpty()){
            return "";
        }
        char ch= str.charAt(0);
        if(ch=='a'){
            return skip2(str.substring(1));
        }else {
            return ch+skip2(str.substring(1));
        }
    }





    static void skip(String p,String up){

        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        up=up.toLowerCase();
        char ch = up.charAt(0);
        if(ch == 'a'){
            skip(p,up.substring(1));
        }else{
            p=p+ch;
            skip(p,up.substring(1));
        }
    }
}
