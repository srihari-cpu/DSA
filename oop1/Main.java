package oop1;

public class Main {
    public static void main(String[] args) {
        Student[] students  = new Student[5];
        Student srihari = new Student(15,"Srihari",23);
        System.out.println(srihari.roll);
        System.out.println(srihari.name);
        System.out.println(srihari.marks);

    }
}

class Student{
    int roll;
    String name;
    float marks;
    Student(){

    }

    Student(int roll,String name,float marks){
        this.roll= roll;
        this.name = name;
        this.marks = marks;
    }
}