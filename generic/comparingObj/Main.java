package generic.comparingObj;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Student srihari = new Student(15,45);
        Student vinay = new Student(14,34);
        Student manideep = new Student(16,24);
        Student naveen = new Student(45,32);
        Student gopi = new Student(18,35);
        Student akhil = new Student(25,37);
        Student bharath = new Student(35,36);
        Student nithish = new Student(13,39);

        Student[] list = {srihari,vinay,manideep,naveen,gopi,akhil,bharath,naveen};

        System.out.println(Arrays.toString(list));
        Arrays.sort(list);
        System.out.println(Arrays.toString(list));

//        if(srihari.compareTo(vinay) < 0){
//            System.out.println("Srihari got less marks");
//        } else if (srihari.compareTo(vinay)>0) {
//            System.out.println("Srihari got more marks");
//        }else {
//            System.out.println("Srihari got equal marks");
//
//        }
    }
}
