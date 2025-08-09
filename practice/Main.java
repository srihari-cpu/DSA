package practice;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Map<Long,Integer> m = new HashMap<>();
        System.out.println(m.getOrDefault(1,6));
    }

}
