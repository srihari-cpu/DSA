package cloning;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        Human human = new Human(21,"Srihari");
        Human sr = (Human) human.clone();
        System.out.println(sr.name);
        System.out.println(Arrays.toString(sr.arr));
        sr.name="Srikanth";
        sr.arr[0]=100;
        System.out.println(human.name);
        System.out.println(sr.name);
        System.out.println(Arrays.toString(human.arr));
        System.out.println(Arrays.toString(sr.arr));
    }
}
