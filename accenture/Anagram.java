package accenture;

import interfaces.extendsDemo.A;

import java.util.Arrays;
import java.util.Scanner;

public class Anagram {
    public static void main(String[] args) {
//        Example:
//        s="listen"
//        t="silent"
//
//        Output:
//        True
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String t = sc.next();
        System.out.println(isAnagram(s,t));
    }
    public static boolean isAnagram(String s,String t){
        s = s.toLowerCase();
        t = t.toLowerCase();
        char[] sc =s.toCharArray();
        char[] tc = t.toCharArray();
        Arrays.sort(sc);
        Arrays.sort(tc);
        if(Arrays.equals(sc,tc)){
            return true;
        }else {
            return false;
        }

    }
}
